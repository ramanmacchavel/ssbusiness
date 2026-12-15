package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.ssbusiness.setup.entity.SSEmployee;

public interface SSEmployeeRepo extends CrudRepository<SSEmployee, Integer>  {

	List<SSEmployee> findByCompanyId(int companyId);
}
