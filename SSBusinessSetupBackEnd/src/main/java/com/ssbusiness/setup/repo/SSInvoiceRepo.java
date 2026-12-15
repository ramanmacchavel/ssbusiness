package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.SSInvoice;

public interface SSInvoiceRepo extends CrudRepository<SSInvoice, Integer> {

	List<SSInvoice> findAllByOrderByInvoiceIdDesc();
	
	List<SSInvoice> findByCategoryIdOrderByInvoiceIdDesc(int categoryId);
}
