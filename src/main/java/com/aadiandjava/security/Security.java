package com.aadiandjava.security;

import java.security.Provider;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.aadiandjava.service.CustomUserDetailsService;

@Configuration
@EnableWebSecurity
public class Security {

	@Bean
	public BCryptPasswordEncoder encoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public SecurityFilterChain manageSecurity(HttpSecurity http)
	{
		
		http.csrf(csrf->csrf.disable()); // disable REST API

		http.authorizeHttpRequests(auth->{
			auth.requestMatchers("/admin").hasRole("ADMIN");
			auth.requestMatchers("/user").hasRole("USER");
			auth.requestMatchers("/contact").hasAnyRole("ADMIN","USER");
			auth.requestMatchers("/createuser","/welcome")
			.permitAll()
			.anyRequest()
			.authenticated();
		}).httpBasic(Customizer.withDefaults())  //for postman basic Authentication
		.formLogin(from->from.permitAll());  
		
		return http.build();
	}
	
	
	@Autowired
	CustomUserDetailsService customUserDetailsService;
	
	//it is helper to database it check data and check user valid or check their role
	@Bean
	public DaoAuthenticationProvider authenticationManager()
	{
		DaoAuthenticationProvider authProvider= new DaoAuthenticationProvider( customUserDetailsService);
	   
		authProvider.setPasswordEncoder(encoder());
		
		
		return authProvider;
	
	}
	
}
