package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.DailyEntry;

public interface DailyEntryRepo extends CrudRepository<DailyEntry, Integer> {

	List<DailyEntry> findByCategoryIdOrderByEntryDateDesc(int categoryId);
	
	List<DailyEntry> findAllByOrderByEntryDateDesc();
}
