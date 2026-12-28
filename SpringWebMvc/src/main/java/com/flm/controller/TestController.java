package com.flm.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.flm.model.User;



@Controller
public class TestController {
	
	@GetMapping("/home")
	public String sayHi(Model model) {
		
		User user = new User();
		model.addAttribute("user" , user);
		
		return "login";
	}
	
	@PostMapping("/login")
	public String loginPage(@RequestParam String email , @RequestParam String password , Model model) {
		
		model.addAttribute("email" , email);
		model.addAttribute("password" , password);
		
		return "data";
	}
	
	
	@PostMapping("/login2")
	public String login2(@ModelAttribute User user , Model model) {
		System.out.println(user);
		model.addAttribute("email", user.getEmail());
		model.addAttribute("password", user.getPassword());
		
		return "data";
	}
	
	
	@GetMapping("/users")
	public String users(Model model) {
		
		List<User> users = new ArrayList<>();
		
		users.add(new User("meher@gamil.com" , "meher456"));
		users.add(new User("krishna@gamil.com" , "krishna566"));
		users.add(new User("prasanna@gamil.com" , "prasanna456"));
		
		model.addAttribute("users" , users);
		
		return "user";
	}
	
	
	
}
