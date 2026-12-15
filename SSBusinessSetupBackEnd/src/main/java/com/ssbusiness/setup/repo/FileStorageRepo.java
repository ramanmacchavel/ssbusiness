package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.SSFileStorage;

public interface FileStorageRepo  extends CrudRepository<SSFileStorage, Integer>{

	List<SSFileStorage> findByCompanyId(int companyId);
	
	List<SSFileStorage> findByCategoryTypeAndCategoryId(int categoryType, int categoryId);
	
	List<SSFileStorage> findByFileStorageIdIn(List<Integer> fileId);
}
