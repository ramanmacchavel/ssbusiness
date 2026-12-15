package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.SSPartners;

public interface SSPartnersRepo extends CrudRepository<SSPartners, Integer>  {

	List<SSPartners> findByCompanyId(int companyId);
	
	int deleteByCompanyId(int companyId);
}
