package com.ssbusiness.setup.repo;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.SSUserDetails;

public interface SSUserDetailsRepo  extends CrudRepository<SSUserDetails, Integer> {

	SSUserDetails findByUserEmail(String userEmail);
}
