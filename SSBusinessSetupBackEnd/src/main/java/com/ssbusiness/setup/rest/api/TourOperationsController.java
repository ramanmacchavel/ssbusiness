package com.ssbusiness.setup.rest.api;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ssbusiness.setup.dto.TourEnquiryViewDto;
import com.ssbusiness.setup.dto.TourEnquiryViewDto.TourEnquiryItineraryItemDto;
import com.ssbusiness.setup.dto.TourEnquiryFollowUpBoardDto;
import com.ssbusiness.setup.dto.TourEnquiryFollowUpBoardDto.TourEnquiryCard;
import com.ssbusiness.setup.dto.TourDetailViewDto;
import com.ssbusiness.setup.dto.TourDetailViewDto.TourItenaryItemDto;
import com.ssbusiness.setup.entity.Driver;
import com.ssbusiness.setup.entity.TourDetail;
import com.ssbusiness.setup.entity.TourEnquiry;
import com.ssbusiness.setup.entity.TourEnquiryItinerary;
import com.ssbusiness.setup.entity.TourItenaryDetail;
import com.ssbusiness.setup.entity.Vehicle;
import com.ssbusiness.setup.repo.DriverRepo;
import com.ssbusiness.setup.repo.TourDetailRepo;
import com.ssbusiness.setup.repo.TourEnquiryItineraryRepo;
import com.ssbusiness.setup.repo.TourEnquiryRepo;
import com.ssbusiness.setup.repo.TourItenaryDetailRepo;
import com.ssbusiness.setup.repo.VehicleRepo;

@RestController
@RequestMapping("/tour-ops")
public class TourOperationsController {

	@Autowired
	private TourEnquiryRepo tourEnquiryRepo;

	@Autowired
	private TourDetailRepo tourDetailRepo;

	@Autowired
	private DriverRepo driverRepo;

	@Autowired
	private VehicleRepo vehicleRepo;

	@Autowired
	private TourItenaryDetailRepo tourItenaryDetailRepo;

	@Autowired
	private TourEnquiryItineraryRepo tourEnquiryItineraryRepo;

	@PostMapping(value = "/tour-enquiries", consumes = "application/json", produces = "application/json")
	public TourEnquiry createTourEnquiry(@RequestBody TourEnquiry tourEnquiry) {
		tourEnquiry.setTourEnquiryId(0);
		normalizeTourEnquiryChildren(tourEnquiry);
		return tourEnquiryRepo.save(tourEnquiry);
	}

	@GetMapping(value = "/tour-enquiries", produces = "application/json")
	public List<TourEnquiry> listTourEnquiries() {
		List<TourEnquiry> tourEnquiries = new ArrayList<>();
		tourEnquiryRepo.findAll().forEach(tourEnquiries::add);
		return tourEnquiries;
	}

	@GetMapping(value = "/tour-enquiries/follow-up-board", produces = "application/json")
	public TourEnquiryFollowUpBoardDto getTourEnquiryFollowUpBoard() {
		TourEnquiryFollowUpBoardDto board = new TourEnquiryFollowUpBoardDto();

		LocalDate today = LocalDate.now();
		LocalDate endOfThisWeek = today.with(DayOfWeek.SUNDAY);
		LocalDate endOfNextWeek = endOfThisWeek.plusWeeks(1);

		for (TourEnquiry enquiry : tourEnquiryRepo.findAll()) {
			TourEnquiryCard card = toTourEnquiryCard(enquiry);
			LocalDate followUpDate = toLocalDate(enquiry.getFollowUpDate());

			if (followUpDate == null) {
				board.getIdle().getItems().add(card);
			} else if (followUpDate.isBefore(today)) {
				board.getOverdue().getItems().add(card);
			} else if (followUpDate.isEqual(today)) {
				board.getDueToday().getItems().add(card);
			} else if (!followUpDate.isAfter(endOfThisWeek)) {
				board.getDueThisWeek().getItems().add(card);
			} else if (!followUpDate.isAfter(endOfNextWeek)) {
				board.getDueNextWeek().getItems().add(card);
			} else {
				board.getDueLater().getItems().add(card);
			}
		}

		board.getOverdue().setCount(board.getOverdue().getItems().size());
		board.getDueToday().setCount(board.getDueToday().getItems().size());
		board.getDueThisWeek().setCount(board.getDueThisWeek().getItems().size());
		board.getDueNextWeek().setCount(board.getDueNextWeek().getItems().size());
		board.getIdle().setCount(board.getIdle().getItems().size());
		board.getDueLater().setCount(board.getDueLater().getItems().size());

		return board;
	}

	@GetMapping(value = "/tour-enquiries/{id}", produces = "application/json")
	public ResponseEntity<TourEnquiry> getTourEnquiry(@PathVariable int id) {
		Optional<TourEnquiry> tourEnquiry = tourEnquiryRepo.findById(id);
		return tourEnquiry.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}

	@GetMapping(value = "/tour-enquiries/{id}/details", produces = "application/json")
	public ResponseEntity<TourEnquiryViewDto> getTourEnquiryDetails(@PathVariable int id) {
		Optional<TourEnquiry> tourEnquiryOpt = tourEnquiryRepo.findById(id);
		if (tourEnquiryOpt.isEmpty()) {
			return ResponseEntity.notFound().build();
		}

		TourEnquiry tourEnquiry = tourEnquiryOpt.get();
		TourEnquiryViewDto response = new TourEnquiryViewDto();
		response.setTourEnquiryId(tourEnquiry.getTourEnquiryId());
		response.setTourDetailId(tourEnquiry.getTourDetailId());
		response.setEnquiryDate(tourEnquiry.getEnquiryDate() == null ? null : new java.sql.Date(tourEnquiry.getEnquiryDate().getTime()));
		response.setAgentName(tourEnquiry.getAgentName());
		response.setStatus(tourEnquiry.getStatus());
		response.setNofDays(tourEnquiry.getNofDays());
		response.setCountry(tourEnquiry.getCountry());
		response.setCity(tourEnquiry.getCity());
		response.setIncludingFlight(tourEnquiry.isIncludingFlight());
		response.setIncludingHotel(tourEnquiry.isIncludingHotel());
		response.setNofAdult(tourEnquiry.getNofAdult());
		response.setNofChild(tourEnquiry.getNofChild());
		response.setNofInfant(tourEnquiry.getNofInfant());
		response.setTravelDate(tourEnquiry.getTravelDate() == null ? null : new java.sql.Date(tourEnquiry.getTravelDate().getTime()));
		response.setTotalAmount(tourEnquiry.getTotalAmount());

		List<TourEnquiryItineraryItemDto> itemDtos = new ArrayList<>();
		for (TourEnquiryItinerary item : tourEnquiryItineraryRepo.findByTourEnquiry_TourEnquiryIdOrderByDayOrdinal(id)) {
			TourEnquiryItineraryItemDto dto = new TourEnquiryItineraryItemDto();
			dto.setTourEnquiryItineraryId(item.getTourEnquiryItineraryId());
			dto.setDayOrdinal(item.getDayOrdinal());
			dto.setTravelDate(item.getTravelDate());
			dto.setService(item.getService());
			dto.setDriverId(item.getDriverId());
			dto.setVehicleId(item.getVehicleId());
			dto.setPickupLocation(item.getPickupLocation());
			dto.setPickupTime(item.getPickupTime());
			dto.setDropLocation(item.getDropLocation());
			dto.setDropTime(item.getDropTime());
			dto.setCost(item.getCost());
			dto.setHotelName(item.getHotelName());
			dto.setTotalCost(item.getTotalCost());
			itemDtos.add(dto);
		}
		response.setItineraries(itemDtos);
		return ResponseEntity.ok(response);
	}

	@PutMapping(value = "/tour-enquiries/{id}", consumes = "application/json", produces = "application/json")
	public ResponseEntity<TourEnquiry> updateTourEnquiry(@PathVariable int id, @RequestBody TourEnquiry tourEnquiry) {
		if (tourEnquiryRepo.existsById(id)) {
			tourEnquiry.setTourEnquiryId(id);
			normalizeTourEnquiryChildren(tourEnquiry);
			return ResponseEntity.ok(tourEnquiryRepo.save(tourEnquiry));
		}
		return ResponseEntity.notFound().build();
	}

	@DeleteMapping(value = "/tour-enquiries/{id}")
	public ResponseEntity<Void> deleteTourEnquiry(@PathVariable int id) {
		if (tourEnquiryRepo.existsById(id)) {
			tourEnquiryRepo.deleteById(id);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}

	@PostMapping(value = "/tour-details", consumes = "application/json", produces = "application/json")
	public TourDetail createTourDetail(@RequestBody TourDetail tourDetail) {
		tourDetail.setTourDetailId(0);
		normalizeTourDetailChildren(tourDetail);
		return tourDetailRepo.save(tourDetail);
	}

	@GetMapping(value = "/tour-details", produces = "application/json")
	public List<TourDetail> listTourDetails() {
		List<TourDetail> tourDetails = new ArrayList<>();
		tourDetailRepo.findAll().forEach(tourDetails::add);
		return tourDetails;
	}

	@GetMapping(value = "/tour-details/{id}", produces = "application/json")
	public ResponseEntity<TourDetail> getTourDetail(@PathVariable int id) {
		Optional<TourDetail> tourDetail = tourDetailRepo.findById(id);
		return tourDetail.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}

	@GetMapping(value = "/tour-details/{id}/with-itinerary", produces = "application/json")
	public ResponseEntity<TourDetailViewDto> getTourDetailWithItinerary(@PathVariable int id) {
		Optional<TourDetail> tourDetailOpt = tourDetailRepo.findById(id);
		if (tourDetailOpt.isEmpty()) {
			return ResponseEntity.notFound().build();
		}

		TourDetail tourDetail = tourDetailOpt.get();
		TourDetailViewDto response = new TourDetailViewDto();
		response.setTourDetailId(tourDetail.getTourDetailId());
		response.setTourName(tourDetail.getTourName());
		response.setTourCity(tourDetail.getTourCity());
		response.setTourCountry(tourDetail.getTourCountry());
		response.setShortDesription(tourDetail.getShortDesription());
		response.setNofDays(tourDetail.getNofDays());
		response.setActualPrice(tourDetail.getActualPrice());
		response.setOfferPrice(tourDetail.getOfferPrice());

		List<TourItenaryItemDto> itemDtos = new ArrayList<>();
		for (TourItenaryDetail item : tourItenaryDetailRepo.findByTourDetail_TourDetailIdOrderByDayOrdinal(id)) {
			TourItenaryItemDto dto = new TourItenaryItemDto();
			dto.setTourItenaryDetailId(item.getTourItenaryDetailId());
			dto.setDayOrdinal(item.getDayOrdinal());
			dto.setTravelDate(item.getTravelDate());
			dto.setService(item.getService());
			dto.setDriverId(item.getDriverId());
			dto.setVehicleId(item.getVehicleId());
			dto.setPickupLocation(item.getPickupLocation());
			dto.setPickupTime(item.getPickupTime());
			dto.setDropLocation(item.getDropLocation());
			dto.setDropTime(item.getDropTime());
			dto.setCost(item.getCost());
			dto.setHotelName(item.getHotelName());
			dto.setTotalCost(item.getTotalCost());
			itemDtos.add(dto);
		}
		response.setItenaryDetails(itemDtos);
		return ResponseEntity.ok(response);
	}

	@PutMapping(value = "/tour-details/{id}", consumes = "application/json", produces = "application/json")
	public ResponseEntity<TourDetail> updateTourDetail(@PathVariable int id, @RequestBody TourDetail tourDetail) {
		if (tourDetailRepo.existsById(id)) {
			tourDetail.setTourDetailId(id);
			normalizeTourDetailChildren(tourDetail);
			return ResponseEntity.ok(tourDetailRepo.save(tourDetail));
		}
		return ResponseEntity.notFound().build();
	}

	private void normalizeTourDetailChildren(TourDetail tourDetail) {
		List<TourItenaryDetail> incoming = tourDetail.getItenaryDetails() == null
				? new ArrayList<>()
				: new ArrayList<>(tourDetail.getItenaryDetails());
		tourDetail.setItenaryDetails(new ArrayList<>());
		for (TourItenaryDetail row : incoming) {
			tourDetail.addItenaryDetail(row);
		}
	}

	private void normalizeTourEnquiryChildren(TourEnquiry tourEnquiry) {
		List<TourEnquiryItinerary> incoming = tourEnquiry.getItineraries() == null
				? new ArrayList<>()
				: new ArrayList<>(tourEnquiry.getItineraries());
		tourEnquiry.setItineraries(new ArrayList<>());
		for (TourEnquiryItinerary row : incoming) {
			tourEnquiry.addItinerary(row);
		}
	}

	private TourEnquiryCard toTourEnquiryCard(TourEnquiry enquiry) {
		TourEnquiryCard card = new TourEnquiryCard();
		card.setTourEnquiryId(enquiry.getTourEnquiryId());
		card.setTourDetailId(enquiry.getTourDetailId());
		card.setAgentName(enquiry.getAgentName());
		card.setStatus(enquiry.getStatus());
		card.setCountry(enquiry.getCountry());
		card.setCity(enquiry.getCity());
		card.setNofDays(enquiry.getNofDays());
		card.setTotalAmount(enquiry.getTotalAmount());
		card.setFollowUpDate(enquiry.getFollowUpDate() == null ? null : new java.sql.Date(enquiry.getFollowUpDate().getTime()));
		return card;
	}

	private LocalDate toLocalDate(Date date) {
		if (date == null) {
			return null;
		}
		return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
	}

	@DeleteMapping(value = "/tour-details/{id}")
	public ResponseEntity<Void> deleteTourDetail(@PathVariable int id) {
		if (tourDetailRepo.existsById(id)) {
			tourDetailRepo.deleteById(id);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}

	@PostMapping(value = "/drivers", consumes = "application/json", produces = "application/json")
	public Driver createDriver(@RequestBody Driver driver) {
		driver.setDriverId(0);
		return driverRepo.save(driver);
	}

	@GetMapping(value = "/drivers", produces = "application/json")
	public List<Driver> listDrivers() {
		List<Driver> drivers = new ArrayList<>();
		driverRepo.findAll().forEach(drivers::add);
		return drivers;
	}

	@GetMapping(value = "/drivers/{id}", produces = "application/json")
	public ResponseEntity<Driver> getDriver(@PathVariable int id) {
		Optional<Driver> driver = driverRepo.findById(id);
		return driver.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}

	@PutMapping(value = "/drivers/{id}", consumes = "application/json", produces = "application/json")
	public ResponseEntity<Driver> updateDriver(@PathVariable int id, @RequestBody Driver driver) {
		if (driverRepo.existsById(id)) {
			driver.setDriverId(id);
			return ResponseEntity.ok(driverRepo.save(driver));
		}
		return ResponseEntity.notFound().build();
	}

	@DeleteMapping(value = "/drivers/{id}")
	public ResponseEntity<Void> deleteDriver(@PathVariable int id) {
		if (driverRepo.existsById(id)) {
			driverRepo.deleteById(id);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}

	@PostMapping(value = "/vehicles", consumes = "application/json", produces = "application/json")
	public Vehicle createVehicle(@RequestBody Vehicle vehicle) {
		vehicle.setVehicleId(0);
		return vehicleRepo.save(vehicle);
	}

	@GetMapping(value = "/vehicles", produces = "application/json")
	public List<Vehicle> listVehicles() {
		List<Vehicle> vehicles = new ArrayList<>();
		vehicleRepo.findAll().forEach(vehicles::add);
		return vehicles;
	}

	@GetMapping(value = "/vehicles/{id}", produces = "application/json")
	public ResponseEntity<Vehicle> getVehicle(@PathVariable int id) {
		Optional<Vehicle> vehicle = vehicleRepo.findById(id);
		return vehicle.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}

	@PutMapping(value = "/vehicles/{id}", consumes = "application/json", produces = "application/json")
	public ResponseEntity<Vehicle> updateVehicle(@PathVariable int id, @RequestBody Vehicle vehicle) {
		if (vehicleRepo.existsById(id)) {
			vehicle.setVehicleId(id);
			return ResponseEntity.ok(vehicleRepo.save(vehicle));
		}
		return ResponseEntity.notFound().build();
	}

	@DeleteMapping(value = "/vehicles/{id}")
	public ResponseEntity<Void> deleteVehicle(@PathVariable int id) {
		if (vehicleRepo.existsById(id)) {
			vehicleRepo.deleteById(id);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}
}
