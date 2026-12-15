package com.ssbusiness.setup.repo;

import java.sql.Date;
import java.util.List;
import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.ReceiveMoney;

public interface ReceiveMoneyRepo extends CrudRepository<ReceiveMoney, Integer> {

	List<ReceiveMoney> findByCategoryIdOrderByReceivedOn(int categoryId);
	
	List<ReceiveMoney> findByCategoryIdAndReceivedOnBetweenOrderByReceivedOnDesc(int categoryId, Date startDate, Date endDate);
	
	List<ReceiveMoney> findByReceivedOnBetweenOrderByReceivedOnDesc(Date startDate, Date endDate);
	
	List<ReceiveMoney> findAllByOrderByReceivedOn();
}
