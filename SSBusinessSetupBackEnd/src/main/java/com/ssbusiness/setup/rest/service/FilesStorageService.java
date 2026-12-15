package com.ssbusiness.setup.rest.service;

import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;
import com.ssbusiness.setup.entity.SSFileStorage;


public interface FilesStorageService {
  public void init();

  public SSFileStorage save(MultipartFile file);

  public SSFileStorage compressThumbnailImages(SSFileStorage fileStorage);
  
  public boolean deleteById(int fileStorageId);
}
