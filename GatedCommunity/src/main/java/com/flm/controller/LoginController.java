package com.flm.controller;

import org.springframework.beans.factory.annotation.Autowired;  
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;
import com.flm.model.Resident;
import com.flm.service.RegisterService;

import jakarta.persistence.Column;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {
	
	@Autowired 
	RegisterService registerService;
	
	@PostMapping("/login")
	public String getResident(HttpServletRequest request , Model model) {
		
		String name = request.getParameter("name");
		String password = request.getParameter("password");
		
		model.addAttribute("name" ,name);
		
		Resident resident = registerService.getResident(name , password);
		
		if(resident == null) {
			
			return "redirect:/";
		}
		
		int id = resident.getId();
		
		model.addAttribute("id", id);
		
		
		if(resident != null) {
			
			sessionStorage(request, name, resident);
			
		//  Integer userId = (Integer) session.getAttribute("userId");
//			

			if(resident.getPresident().equals("Yes")) {
				
				return "ownerdashboard";
			}
			else {
								
				return "resdashboard";			
			}
		}
		
		return "redirect:/";
	}

	private void sessionStorage(HttpServletRequest request, String name, Resident resident) {
		HttpSession session = request.getSession(true);
		
		session.setAttribute("name", name);
		session.setAttribute("id", resident.getId());
		session.setAttribute("age", resident.getAge());
		session.setAttribute("phone", resident.getPhone());
		session.setAttribute("floor", resident.getFloor());
		session.setAttribute("flatno", resident.getFlatNo());
		session.setAttribute("president", resident.getPresident());
		session.setAttribute("resident", resident.getResident());
	}
}
