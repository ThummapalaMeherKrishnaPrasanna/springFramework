package com.flm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.flm.model.Complaint;
import com.flm.model.Resident;
import com.flm.service.ComplaintService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class ComplaintController {
	
	@Autowired 
	ComplaintService complaintService;
	
	
	
	@GetMapping("/complaints")
	public String complaint(@RequestParam("name") String name , @RequestParam("id") int id, Model model) {
		
		model.addAttribute("name" , name);
		model.addAttribute("id", id);
		
		return "complaints";
	}
	
	@PostMapping("/addComplaint")
	public String addComplaint(HttpServletRequest request , Model model) {
		
		/* Integer resId = Integer.parseInt(request.getParameter("Resisdentid")); */
		String name = request.getParameter("name");
		Integer id = Integer.parseInt(request.getParameter("id"));
		String title = request.getParameter("title");
		Integer floor = Integer.parseInt(request.getParameter("floor"));
		Integer flatNo =Integer.parseInt(request.getParameter("flatno"));
		String status = request.getParameter("status");
		String descrption = request.getParameter("description");
				
	   
		complaintService.addComplaint(id ,name, title , floor, flatNo ,status, descrption);
		
		HttpSession session = request.getSession(false); 
		
		session.setAttribute("userId", id);
		session.setAttribute("status", status);
		
		  
		return "resdashboard";
		
	}
	
	
//	@GetMapping("/viewcompalints")
//	public String viewComplaints() {
//		
//		return "viewcomplaints";
//	}
	
	@GetMapping("/solvedcomplaints")
	public String solvedComplaints(HttpServletRequest request, Model model) {
		
		HttpSession session = request.getSession(false); 
		
		Integer userId = (Integer) session.getAttribute("id");
		
		List<Complaint> complaintsSolvedList = complaintService.getSolvedResidentComplaints(userId);
		
		model.addAttribute("complaintsSolvedList",complaintsSolvedList);
		
		return "solvedcomplaints";
	}
	
	@GetMapping("/viewcompalints")
	public String viewAllComplaints(HttpServletRequest request, Model model) {
		
		HttpSession session = request.getSession(false); 
		
		Integer userId = (Integer) session.getAttribute("id");
		
		String status = complaintService.getStatus(userId);
		
		System.out.println("userId : " + userId);
		System.out.println("Status : " + status);
		
		List<Complaint> complaintsList = complaintService.getResidentComplaints(userId , status);
		
		model.addAttribute("complaintsList" , complaintsList);
		
//		model.addAttribute("id" , id);
//		model.addAttribute("status" ,status);
		
		return "viewcomplaints";
	}
}
