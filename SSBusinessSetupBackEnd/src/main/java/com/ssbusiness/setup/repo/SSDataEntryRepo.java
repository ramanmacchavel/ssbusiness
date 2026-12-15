package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.ssbusiness.setup.entity.SSDataEntry;

public interface SSDataEntryRepo  extends CrudRepository<SSDataEntry, Integer>{

	List<SSDataEntry> findBycategoryId(int categoryId);
}
