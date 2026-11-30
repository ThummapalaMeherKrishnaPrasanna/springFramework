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
public class ComplaintDao {
	
	@Autowired
	SessionFactory sessionFactory;
	
	@Transactional
	public void addCompalint(Complaint complaintObject) {
		
	Session session = getSession();
	
	complaintObject.setStatus("Pending");
	
	session.persist(complaintObject);
	
	}
	
	@Transactional
	public String getStatus(int userId) {
		
		Session session = getSession();
		
		Complaint complaint = session.find(Complaint.class , userId);
		
		return complaint.getStatus();
		
	}
	
	
	@Transactional
	public List<Complaint> getResidentComplaints(int userId , String status) {
			
		Session session = getSession();
		
		SelectionQuery<Complaint> query = session.createSelectionQuery("From Complaint where userId= :userId And (status = :status1 OR status = :status2)" , Complaint.class );
		
		query.setParameter("userId", userId);
		query.setParameter("status1", status);
		query.setParameter("status2", "Progress");

		List<Complaint> list = query.list();
		
		return list;
		
	}
	
	
	public Session getSession() {
		
		Session session = sessionFactory.getCurrentSession();
		
		return session;
	}
	
	@Transactional
	public List<Complaint> getSolvedResidentComplaints(int userId) {

		Session session = getSession();
		
		SelectionQuery<Complaint> query = session.createSelectionQuery("From Complaint where userId= :userId And status= :status" , Complaint.class );
		
		query.setParameter("userId", userId);
		query.setParameter("status", "Solved");

		List<Complaint> list = query.list();
		
		return list;
	}
}
