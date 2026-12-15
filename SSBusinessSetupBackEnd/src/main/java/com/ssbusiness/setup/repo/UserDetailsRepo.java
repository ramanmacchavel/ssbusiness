package com.ssbusiness.setup.repo;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.UserDetails;

public interface UserDetailsRepo extends CrudRepository<UserDetails, Integer>  {

	UserDetails findByEmail(String userEmail);
}
