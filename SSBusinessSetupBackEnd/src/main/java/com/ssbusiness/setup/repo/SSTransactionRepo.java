package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.SSTransaction;

public interface SSTransactionRepo extends CrudRepository<SSTransaction, Integer> {

	SSTransaction findTop1ByOrderByTransationIdDesc();
	
	List<SSTransaction> findAllByOrderByTransationIdDesc();
}
