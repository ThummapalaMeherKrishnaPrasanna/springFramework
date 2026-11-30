package com.flm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.flm.dao.ComplaintDao;
import com.flm.model.Complaint;

@Component
public class ComplaintService {
	
	@Autowired
	ComplaintDao complaintDao;
	
	public void addComplaint(int userId ,String name, String title, Integer floor, Integer flatNo,String status, String descrption) {
		
		Complaint complaintObject = new Complaint(userId ,name , title , floor , flatNo, status, descrption);
		
		complaintDao.addCompalint(complaintObject);
		
	}

	public List<Complaint> getResidentComplaints(int userId , String status) {

		return complaintDao.getResidentComplaints(userId , status);
	}

	
	public String getStatus(int id) {
		
		return complaintDao.getStatus(id);
	}

	public List<Complaint> getSolvedResidentComplaints(int userId) {
		
		return complaintDao.getSolvedResidentComplaints(userId);
	}
	
}
