package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.ssbusiness.setup.entity.SSTourAttraction;

public interface SSTourAttractionRepo extends CrudRepository<SSTourAttraction, Integer>  {

	List<SSTourAttraction> findBySsTourItenaryId(int ssTourItenaryId);
}
