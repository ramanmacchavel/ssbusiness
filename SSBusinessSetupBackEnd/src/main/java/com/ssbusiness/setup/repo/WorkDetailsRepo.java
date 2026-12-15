package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.ssbusiness.setup.entity.DailyWork;
import com.ssbusiness.setup.entity.WorkDetails;

public interface WorkDetailsRepo extends CrudRepository<WorkDetails, Integer> {

	List<WorkDetails> findByDailyWorkIdOrderByWorkDetailsId(int dailyWorkId);
	
	WorkDetails findFirstByWorkCategoryOrderByWorkDetailsIdDesc(int workCategory);
	
	WorkDetails findFirstByDailyWorkIdOrderByWorkDetailsIdDesc(int dailyWorkId);
}
