package com.aadiandjava.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeRestController {

	
	//Every one it access-without login
		@GetMapping("/welcome")
		public String welcome()
		{
			return "welcome I am aadi";
		}
		
		//Admin
		@GetMapping("/admin")
		public String admin()
		{
			return "Welcome AdDMIN";
		}
		
		//User
		@GetMapping("/user")
		public String user()
		{
			return "Welcome USER";
		}
		
		//Admin /user both can acess that
		@GetMapping("/contact")
		public String contact() 
		{
			return "+91899963901";
		}
	}


