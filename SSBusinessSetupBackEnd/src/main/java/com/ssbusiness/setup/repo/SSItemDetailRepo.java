package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.ssbusiness.setup.entity.SSItemDetail;

public interface SSItemDetailRepo extends CrudRepository<SSItemDetail, Integer> {

	List<SSItemDetail> findByItemCategoryAndItemCategoryId(int itemCategory, int itemCategoryId);
	
	List<SSItemDetail> findByItemCategoryAndItemCategoryIdAndItemDetailIdNotIn(int itemCategory, int itemCategoryId, List<Integer> idList);
	
	int deleteByItemCategoryAndItemCategoryId(int itemCategory, int itemCategoryId);
}
