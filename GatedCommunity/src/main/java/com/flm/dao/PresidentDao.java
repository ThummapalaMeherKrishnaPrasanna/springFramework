package com.flm.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.SelectionQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.flm.model.Complaint;

import jakarta.transaction.Transactional;

@Component
public class PresidentDao {
	
	@Autowired
	SessionFactory sessionFactory;
	
	@Transactional
	public List<Complaint> getResidentComplaints(){
		
		Session session = getSession();
		
		SelectionQuery<Complaint> query = session.createSelectionQuery("From Complaint", Complaint.class);
		
		List<Complaint> list = query.list();
		
		return list;
		
	}
	
	
	public Session getSession() {
	
		Session session = sessionFactory.getCurrentSession();
		
		return session;
	}

	@Transactional
	public String updateResidentComplaintStatus(int id , String status) {
		
		Session session = getSession();
		
		Complaint complaint = session.find(Complaint.class , id);
		
		complaint.setStatus(status);
		
		return complaint.getStatus();
		
	}
}
