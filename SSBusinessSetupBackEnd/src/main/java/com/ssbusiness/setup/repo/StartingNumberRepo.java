package com.ssbusiness.setup.repo;

import org.springframework.data.repository.CrudRepository;

import com.ssbusiness.setup.entity.StartingNumber;

public interface StartingNumberRepo extends CrudRepository<StartingNumber, Integer> {

}
