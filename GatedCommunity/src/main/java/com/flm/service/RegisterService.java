package com.flm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.flm.dao.RegisterDao;
import com.flm.model.Resident;

@Component
public class RegisterService {
	
	@Autowired
	RegisterDao registerDao;

	public Resident saveResident(String name, String password, Double phone, Integer age, Integer floor, Integer flatno,
			String gender, String president, String resident) {
		
		Resident residentObj = new Resident(name ,password, age, gender, phone, floor, flatno, president, resident);
		
//		System.out.println(residentObj);
		
		Resident saveResident = registerDao.saveResident(residentObj);
		
		return saveResident;
		
	}

	public Resident getResident(String name, String password) {
		
		Resident resident = registerDao.getResident(name ,password);
		
		if(resident != null && resident.getPassword().equals(password)) {
			
			return resident;
		}
		
		return null;
	}
}
