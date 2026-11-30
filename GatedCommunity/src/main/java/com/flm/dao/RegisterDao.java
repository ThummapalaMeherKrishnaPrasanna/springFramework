package com.flm.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.SelectionQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.flm.model.Resident;

import jakarta.transaction.Transactional;

@Component
public class RegisterDao {
	
	@Autowired
	SessionFactory sessionFactory;
	
    @Transactional
	public Resident saveResident(Resident residentObj) {
		
		Session session = getSession();
		
		session.persist(residentObj);
		
		return residentObj;
		
	}
    
   
    @Transactional
    public Resident getResident(String name, String password) {
	
    	Session session = getSession();
    
    	SelectionQuery<Resident> query = session.createSelectionQuery("From Resident where name = ?1", Resident.class);
    		
    	query.setParameter(1, name);
    	
    	Resident resident = query.uniqueResult();
    	
    	return resident;
    	
	}

	public Session getSession() {
		
		Session session = sessionFactory.getCurrentSession();
		
		return session;
	}

	
}
