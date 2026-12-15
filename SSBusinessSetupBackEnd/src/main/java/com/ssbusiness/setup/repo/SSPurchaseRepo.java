package com.ssbusiness.setup.repo;

import java.sql.Date;
import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.SSPurchase;

public interface SSPurchaseRepo extends CrudRepository<SSPurchase, Integer> {

	List<SSPurchase> findByCategoryIdOrderByPurchaseIdDesc(int categoryId);
	
	List<SSPurchase> findAllByOrderByPurchaseIdDesc();
	
	List<SSPurchase> findByChequePaymentDateBetweenOrderByChequePaymentDateDesc(Date startDate, Date endDate);
}

