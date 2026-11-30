package com.flm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.flm.model.Complaint;
import com.flm.service.PresidentService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class PresidentController {
	
	@Autowired
	PresidentService presidentService;
	
	@GetMapping("/residentcomplaints")
	public String getResidentComplaints(Model model) {
		
		List<Complaint> complaintsList = presidentService.getResidentComplaints();
		
		model.addAttribute("complaintsList" , complaintsList);
	
		return "ownerreceived";
	}
	
	@GetMapping("/update/{id}/{name}")
	public String chooseResidentComplaintStatus(@PathVariable("id") int id ,@PathVariable("name") String name , Model model) {
		
		
		model.addAttribute("id", id);
		model.addAttribute("name" , name);
		return "presidentupdate";
	}
	
	@GetMapping("/updatestatus/{id}/{name}")
	public String updateResidentComplaintStatus(HttpServletRequest request , @PathVariable("id") int id, @PathVariable("name") String name, Model model) {
		
		String status = request.getParameter("status");
		
		model.addAttribute("id" , id);
		model.addAttribute("status" , status);
		model.addAttribute("name" ,name);
		
		presidentService.updateResidentComplaintStatus(id ,status);
		
		return "updatestatus";
	}
}
