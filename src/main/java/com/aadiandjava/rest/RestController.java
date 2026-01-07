package com.aadiandjava.rest;
import com.aadiandjava.security.Security;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.aadiandjava.entity.User;
import com.aadiandjava.repository.UserRepository;

@org.springframework.web.bind.annotation.RestController
public class RestController {

    private final Security security;

	@Autowired
	UserRepository userRepository;
	
	
	@Autowired
	BCryptPasswordEncoder encoder;

    RestController(Security security) {
        this.security = security;
    } //used is Bcryptpass
	
	
	@PostMapping("/createuser")
	public ResponseEntity<User> createUser(@RequestBody User user)
	{
		//id,username,password,role
		
		user.setPassword(encoder.encode(user.getPassword()));
		
		// 3037 se jo start karege vo admin ho jayega
		if(user.getUsername().startsWith("3037"))
		{
			user.setRole("ADMIN");
		}
		else
		{
			user.setRole("USER");
		}
		
		
		User saveduser =userRepository.save(user);
		
		return new ResponseEntity<User>(saveduser,HttpStatus.CREATED);
		
	}
	
		
	
}
