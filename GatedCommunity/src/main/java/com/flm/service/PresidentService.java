package com.flm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.flm.dao.PresidentDao;
import com.flm.model.Complaint;

@Component
public class PresidentService {

	@Autowired
	PresidentDao presidentDao;	
	
	public List<Complaint> getResidentComplaints() {
		
		return presidentDao.getResidentComplaints();
	}

	public void updateResidentComplaintStatus(int id , String status) {
		
	 presidentDao.updateResidentComplaintStatus(id , status);
	}
	
	
}
