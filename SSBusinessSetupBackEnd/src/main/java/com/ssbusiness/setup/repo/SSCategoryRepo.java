package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.ssbusiness.setup.entity.SSCategory;

public interface SSCategoryRepo extends CrudRepository<SSCategory, Integer> {

	List<SSCategory> findByCategoryType(int categoryType);
}
