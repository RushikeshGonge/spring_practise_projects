package com.app.controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.entity.UserEntity;

@RestController
@RequestMapping("/demo")
public class HelloController {
	
	@GetMapping("/hello")
	public String hello()
	{
		return "Hello, welcome to spring security...";
	}
	
	@GetMapping("/time")
	public LocalDateTime getTime()
	{
		return LocalDateTime.now();
	}
	
	@Autowired
	AuthenticationManager authManager;
	
	@PostMapping("/authenticate")
	public ResponseEntity<Boolean> authenticate(@RequestBody UserEntity userEntity)
	{
		try {
			UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(userEntity.getUserName(), userEntity.getPassword());
			authManager.authenticate(authenticationToken);
			return new ResponseEntity<Boolean>(true,HttpStatus.OK);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<Boolean>(false,HttpStatus.BAD_REQUEST);
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
