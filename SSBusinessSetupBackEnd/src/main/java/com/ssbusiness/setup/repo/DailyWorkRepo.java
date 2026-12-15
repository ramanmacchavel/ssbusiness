package com.ssbusiness.setup.repo;

import java.sql.Date;
import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.DailyWork;

public interface DailyWorkRepo extends CrudRepository<DailyWork, Integer> {

	List<DailyWork> findByUserIdOrderByDailyWorkId(int userId);
	
	List<DailyWork> findByWorkCategoryOrderByDailyWorkId(int workCategory);
	
	DailyWork findFirstByDailyWorkIdLessThanAndWorkCategoryOrderByDailyWorkIdDesc(int dailyWorkId, int workCategory);
	
	List<DailyWork> findByDailyWorkIdGreaterThanAndWorkCategoryOrderByDailyWorkId(int dailyWorkId, int workCategory);
	
	List<DailyWork> findByWorkCategoryAndWorkDateBetweenOrderByDailyWorkIdDesc(int workCategory, Date startDate, Date endDate);
	
	List<DailyWork> findByWorkDateBetweenOrderByDailyWorkIdDesc(Date startDate, Date endDate);
	
	List<DailyWork> findAllByOrderByWorkDate();
}
