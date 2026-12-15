package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.SSTourInvoiceItem;

public interface SSTourInvoiceItemRepo extends CrudRepository<SSTourInvoiceItem, Integer> {

	List<SSTourInvoiceItem> findBySsTourInvoiceIdOrderBySsTourInvoiceItemId(int ssTourInvoiceId);
	
	
}
