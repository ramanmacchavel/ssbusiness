package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.Company;

public interface CompanyRepo extends CrudRepository<Company, Integer>{

	List<Company> findByUserId(int userId);
	
	Company findByCompanyId(int companyId);
}
