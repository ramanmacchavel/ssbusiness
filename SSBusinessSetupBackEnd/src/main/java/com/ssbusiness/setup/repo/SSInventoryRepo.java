package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.SSInventory;

public interface SSInventoryRepo extends CrudRepository<SSInventory, Integer> {

	List<SSInventory> findByCategoryId(int categoryId);
	
}
