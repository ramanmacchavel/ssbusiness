package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.ContactDetails;

public interface ContactDetailsRepo extends CrudRepository<ContactDetails, Integer> {

	int deleteByContactTypeAndTypeId(int contactType, int typeId);
	
	List<ContactDetails> findByContactTypeAndTypeId(int contactType, int typeId);
}
