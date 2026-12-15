package com.ssbusiness.setup.dto;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class TourEnquiryFollowUpBoardDto {

	private Bucket overdue = new Bucket();
	private Bucket dueToday = new Bucket();
	private Bucket dueThisWeek = new Bucket();
	private Bucket dueNextWeek = new Bucket();
	private Bucket idle = new Bucket();
	private Bucket dueLater = new Bucket();

	public TourEnquiryFollowUpBoardDto() {
		overdue.setKey("overdue");
		overdue.setTitle("Overdue");
		dueToday.setKey("dueToday");
		dueToday.setTitle("Due today");
		dueThisWeek.setKey("dueThisWeek");
		dueThisWeek.setTitle("Due this week");
		dueNextWeek.setKey("dueNextWeek");
		dueNextWeek.setTitle("Due next week");
		idle.setKey("idle");
		idle.setTitle("Idle");
		dueLater.setKey("dueLater");
		dueLater.setTitle("Due later");
	}

	public Bucket getOverdue() {
		return overdue;
	}

	public void setOverdue(Bucket overdue) {
		this.overdue = overdue;
	}

	public Bucket getDueToday() {
		return dueToday;
	}

	public void setDueToday(Bucket dueToday) {
		this.dueToday = dueToday;
	}

	public Bucket getDueThisWeek() {
		return dueThisWeek;
	}

	public void setDueThisWeek(Bucket dueThisWeek) {
		this.dueThisWeek = dueThisWeek;
	}

	public Bucket getDueNextWeek() {
		return dueNextWeek;
	}

	public void setDueNextWeek(Bucket dueNextWeek) {
		this.dueNextWeek = dueNextWeek;
	}

	public Bucket getIdle() {
		return idle;
	}

	public void setIdle(Bucket idle) {
		this.idle = idle;
	}

	public Bucket getDueLater() {
		return dueLater;
	}

	public void setDueLater(Bucket dueLater) {
		this.dueLater = dueLater;
	}

	public static class Bucket {
		private String key;
		private String title;
		private int count;
		private List<TourEnquiryCard> items = new ArrayList<>();

		public String getKey() {
			return key;
		}

		public void setKey(String key) {
			this.key = key;
		}

		public String getTitle() {
			return title;
		}

		public void setTitle(String title) {
			this.title = title;
		}

		public int getCount() {
			return count;
		}

		public void setCount(int count) {
			this.count = count;
		}

		public List<TourEnquiryCard> getItems() {
			return items;
		}

		public void setItems(List<TourEnquiryCard> items) {
			this.items = items;
		}
	}

	public static class TourEnquiryCard {
		private int tourEnquiryId;
		private int tourDetailId;
		private String agentName;
		private int status;
		private String country;
		private String city;
		private int nofDays;
		private Date followUpDate;
		private float totalAmount;

		public int getTourEnquiryId() {
			return tourEnquiryId;
		}

		public void setTourEnquiryId(int tourEnquiryId) {
			this.tourEnquiryId = tourEnquiryId;
		}

		public int getTourDetailId() {
			return tourDetailId;
		}

		public void setTourDetailId(int tourDetailId) {
			this.tourDetailId = tourDetailId;
		}

		public String getAgentName() {
			return agentName;
		}

		public void setAgentName(String agentName) {
			this.agentName = agentName;
		}

		public int getStatus() {
			return status;
		}

		public void setStatus(int status) {
			this.status = status;
		}

		public String getCountry() {
			return country;
		}

		public void setCountry(String country) {
			this.country = country;
		}

		public String getCity() {
			return city;
		}

		public void setCity(String city) {
			this.city = city;
		}

		public int getNofDays() {
			return nofDays;
		}

		public void setNofDays(int nofDays) {
			this.nofDays = nofDays;
		}

		public Date getFollowUpDate() {
			return followUpDate;
		}

		public void setFollowUpDate(Date followUpDate) {
			this.followUpDate = followUpDate;
		}

		public float getTotalAmount() {
			return totalAmount;
		}

		public void setTotalAmount(float totalAmount) {
			this.totalAmount = totalAmount;
		}
	}
}
