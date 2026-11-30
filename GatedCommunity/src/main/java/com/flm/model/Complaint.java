package com.flm.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "complaints")
public class Complaint {
	
	@Id
	@Column(name ="complaint_id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private int userId;
	
	@Column(name ="complainter_name" , nullable = false)
	private String name;
	
	@Column(nullable = false)
	private String titleIssue;
	
	
	private String status="Pending";
	
	private int floor;
	
	@Column(name = "flat_No")
	private int flatNo;
	
	@Column(nullable = false)
	private String description;

	
	

	public Complaint(int userId, String name, String titleIssue, int floor, int flatNo, String status ,String description) {
		super();
		this.userId = userId;
		this.name = name;
		this.titleIssue = titleIssue;
		this.floor = floor;
		this.flatNo = flatNo;
		this.status = status;
		this.description = description;
	}

	public Complaint() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}


	public int getUserId() {
		return userId;
	}
    
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getTitleIssue() {
		return titleIssue;
	}

	public void setTitleIssue(String titleIssue) {
		this.titleIssue = titleIssue;
	}
	
	

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getFloor() {
		return floor;
	}

	public void setFloor(int floor) {
		this.floor = floor;
	}

	public int getFlatNo() {
		return flatNo;
	}

	public void setFlatNo(int flatNo) {
		this.flatNo = flatNo;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return "Complaint [id=" + id + ", userId=" + userId + ", name=" + name + ", titleIssue=" + titleIssue
				+ ", Status=" + status + ", floor=" + floor + ", flatNo=" + flatNo + ", description=" + description
				+ "]";
	}

	 

}
