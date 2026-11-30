package com.flm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.flm.model.Resident;
import com.flm.service.RegisterService;

import jakarta.servlet.http.HttpServletRequest;


@Controller
public class RegisterController {
	
	@Autowired
	RegisterService registerService;
	
	@GetMapping("/register")
	public String register() {
		
		return "register";
	}
	
	@PostMapping("/register")
	public String saveResident(HttpServletRequest request) {
		
		String name = request.getParameter("name");
		String password = request.getParameter("password");
		double phone = Double.parseDouble(request.getParameter("phone"));
		Integer age = Integer.parseInt(request.getParameter("age"));
		Integer floor = Integer.parseInt(request.getParameter("floor"));
		Integer flatno = Integer.parseInt(request.getParameter("flatno"));
		String gender = request.getParameter("gender");
		String president = request.getParameter("president");
		String resident = request.getParameter("resident");
		
		Resident saveResident = registerService.saveResident(name, password, phone, age, floor, flatno, gender, president, resident);
		
		System.out.println(saveResident);
		
		if(saveResident == null) {
			
			return "register";
		}
		
		return "redirect:/";
	}
	

	
}
