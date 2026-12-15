package com.ssbusiness.setup.repo;

import java.util.List;
import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.CompanyEmployee;

public interface CompanyEmployeeRepo extends CrudRepository<CompanyEmployee, Integer> {

	List<CompanyEmployee> findByCategoryId(int categoryId);
}
