package com.ssbusiness.setup.repo;

import java.sql.Date;
import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.SpendMoney;

public interface SpendMoneyRepo extends CrudRepository<SpendMoney, Integer> {

	List<SpendMoney> findByCategoryIdOrderBySpentDate(int categoryId);
	
	List<SpendMoney> findByCategoryIdAndSpentDateBetweenOrderBySpentDateDesc(int categoryId, Date startDate, Date endDate);
	
	List<SpendMoney> findBySpentDateBetweenOrderBySpentDateDesc(Date startDate, Date endDate);
	
	List<SpendMoney> findAllByOrderBySpentDate();
}
