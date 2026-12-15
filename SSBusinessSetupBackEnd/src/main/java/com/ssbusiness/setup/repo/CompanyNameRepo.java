package com.ssbusiness.setup.repo;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.CompanyName;

public interface CompanyNameRepo extends CrudRepository<CompanyName, Integer> {

}
