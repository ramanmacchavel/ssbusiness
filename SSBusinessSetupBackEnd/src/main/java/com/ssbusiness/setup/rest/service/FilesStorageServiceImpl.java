package com.ssbusiness.setup.rest.service;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageOutputStream;
import org.apache.commons.io.FilenameUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ssbusiness.setup.entity.SSFileStorage;
import com.ssbusiness.setup.repo.FileStorageRepo;

import jakarta.annotation.PostConstruct;

@Service
public class FilesStorageServiceImpl implements FilesStorageService {

    private static final Logger log = LoggerFactory.getLogger(FilesStorageServiceImpl.class);
    @Autowired
    FileStorageRepo fileStorageRepo;

    private Path path = null;
    @Value( "${fileStorageImages}" ) 
    private String fileStorageImages;

    @PostConstruct
    public void init() {
        System.out.println("init is invoked");
        path = Paths.get(fileStorageImages);
        try {
            Files.createDirectories(path);
            log.info("File storage directory verified at {}", path.toAbsolutePath());
        } catch (IOException e) {
            log.error("Failed to create storage directory {}", path.toAbsolutePath(), e);
        }
    }

    @Override
    public SSFileStorage save(MultipartFile file) {
        try {
            SSFileStorage fileStorage = new SSFileStorage();
            Random genFileName = new Random();
            Long fileName;
            do {
            fileName = genFileName.nextLong();
            }while (fileName < 0);
            
            Files.createDirectories(path);
            Path resolvedPath = path.resolve(fileName + "." + FilenameUtils.getExtension(file.getOriginalFilename()));
            Files.copy(file.getInputStream(), resolvedPath, StandardCopyOption.REPLACE_EXISTING);
            fileStorage.setFileName(fileName + "." + FilenameUtils.getExtension(file.getOriginalFilename()));
            fileStorageRepo.save(fileStorage);
            System.out.println(fileStorage.getFileStorageId());
            return fileStorage;
        } catch (Exception e) {
            log.error("Failed to store file to {}", path, e);
            throw new RuntimeException("Could not store the file. Error: " + e.getMessage());
        }
    }

    private void compressImage(String fileName) {
        File input = new File(fileName);
        BufferedImage image = null;
		try {
			image = ImageIO.read(input);
		} catch (IOException e) {
			e.printStackTrace();
		}

        File output = new File(fileName);
        OutputStream out = null;
		try {
			out = new FileOutputStream(output);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}

        ImageWriter writer =  ImageIO.getImageWritersByFormatName("jpg").next();
        ImageOutputStream ios = null;
		try {
			ios = ImageIO.createImageOutputStream(out);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        writer.setOutput(ios);

        ImageWriteParam param = writer.getDefaultWriteParam();
        if (param.canWriteCompressed()){
            param.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
            param.setCompressionQuality(0.2f);
        }

        try {
			writer.write(null, new IIOImage(image, null, null), param);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        try {
			out.close();
			ios.close();
			writer.dispose();
		} catch (IOException e) {
			e.printStackTrace();
		}
    }

	@Override
	public SSFileStorage compressThumbnailImages(SSFileStorage fileStorage) {
		// TODO Auto-generated method stub
		return null;
	}

    @Override
    public boolean deleteById(int fileStorageId) {
        try {
            return fileStorageRepo.findById(fileStorageId).map(record -> {
                if (record.getFileName() != null) {
                    Path target = path.resolve(record.getFileName());
                    try {
                        Files.deleteIfExists(target);
                        log.info("Deleted file on disk: {}", target.toAbsolutePath());
                    } catch (IOException ioe) {
                        log.warn("Failed to delete file on disk: {}", target.toAbsolutePath(), ioe);
                    }
                }
                fileStorageRepo.deleteById(fileStorageId);
                return true;
            }).orElse(false);
        } catch (Exception e) {
            log.error("Failed to delete fileStorageId {}", fileStorageId, e);
            return false;
        }
    }

}
