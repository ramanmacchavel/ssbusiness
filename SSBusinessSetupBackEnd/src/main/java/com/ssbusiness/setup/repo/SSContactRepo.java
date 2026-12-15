package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.SSContact;

public interface SSContactRepo extends CrudRepository<SSContact, Integer> {

	List<SSContact> findByCategoryId(int categoryId);
}
