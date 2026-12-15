package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.SSTourItenary;

public interface SSTourItenaryRepo extends CrudRepository<SSTourItenary, Integer>  {

	List<SSTourItenary> findBySsTourPackageId(int ssTourPackageId);
}
