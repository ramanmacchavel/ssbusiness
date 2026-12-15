package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.ssbusiness.setup.entity.SSTourInvoice;

public interface SSTourInvoiceRepo extends CrudRepository<SSTourInvoice, Integer> {

	List<SSTourInvoice> findAllByOrderBySsTourInvoiceId();
	
	List<SSTourInvoice> findByCategoryIdOrderBySsTourInvoiceId(int categoryId);
}
