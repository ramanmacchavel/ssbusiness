package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.SSVisaCategory;

public interface SSVisaCategoryRepo extends CrudRepository<SSVisaCategory, Integer>{

	List<SSVisaCategory> findByVisaTypeNumber(int visaTypeNumber);
}
