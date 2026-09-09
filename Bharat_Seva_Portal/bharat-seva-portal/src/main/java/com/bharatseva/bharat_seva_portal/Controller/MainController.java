package com.bharatseva.bharat_seva_portal.Controller;

import org.springframework.stereotype.Controller; 
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

	@GetMapping("/")
	public String homepage() {
		return "index";
	}
	@GetMapping("/services")
	public String ServicePage() {
		return "services";
	}
	
	@GetMapping("/schemes")
	public String ShowScheme() {
		return "schemes";
	}
	
	@GetMapping("/jobs")
	public String  ShowJobs() {
		return "jobs";
	}
	
	@GetMapping("/Scholarship")
	public String ShowScholarship() {
		return "Scholarship";
	}
	
	@GetMapping("/Dashboard")
	public String showDashboard() {
		return "Dashboard";
	}
	@GetMapping("/Login")
	public String Showlogin() {
		return "Login";
	}
	
	@GetMapping("/register")
	public String showRegister() {
		return "register";
	}
}
