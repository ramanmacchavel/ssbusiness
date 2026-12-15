package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.ssbusiness.setup.entity.SSCompanyList;

public interface SSCompanyListRepo extends CrudRepository<SSCompanyList, Integer>  {

	List<SSCompanyList> findByCategoryId(int categoryId);
	
	List<SSCompanyList> findAllByOrderByCompanyListId();
}
