package com.ssbusiness.setup.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.ssbusiness.setup.entity.TourEnquiryItinerary;

public interface TourEnquiryItineraryRepo extends CrudRepository<TourEnquiryItinerary, Integer> {

	List<TourEnquiryItinerary> findByTourEnquiry_TourEnquiryIdOrderByDayOrdinal(int tourEnquiryId);
}
