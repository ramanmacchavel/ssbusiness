package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.ssbusiness.setup.entity.TourItenaryDetail;

public interface TourItenaryDetailRepo extends CrudRepository<TourItenaryDetail, Integer> {

	List<TourItenaryDetail> findByTourDetail_TourDetailIdOrderByDayOrdinal(int tourDetailId);
}
