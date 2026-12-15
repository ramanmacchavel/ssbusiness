package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.SSTicketList;

public interface SSTicketListRepo extends CrudRepository<SSTicketList, Integer> {

	List<SSTicketList> findBySsInventoryIdOrderByOrdinal(int ssInventoryId);
	
	List<SSTicketList> findByTicketNumber(String ticketNumber);
	
	List<SSTicketList> findBySendToIgnoreCaseContaining(String sendTo);
	
	int deleteBySsInventoryId(int ssInventoryId);
	
	List<SSTicketList> findByTicketNumberInAndSsInventoryIdIn(List<String> ticketList, List<Integer> invetoryIdList);
}
