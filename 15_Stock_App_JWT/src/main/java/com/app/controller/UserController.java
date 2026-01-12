package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.UserDto;
import com.app.entity.UserEntity;
import com.app.utils.JwtUtils;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	AuthenticationManager authManager;
	
	@Autowired
	JwtUtils jwtUtils;

   
	
	@PostMapping("/authenticate")
	public ResponseEntity<UserDto> authenticate(@RequestBody UserDto userDto){
		try {
			UsernamePasswordAuthenticationToken auth=new UsernamePasswordAuthenticationToken(userDto.getUserName(), userDto.getPassword());
			authManager.authenticate(auth);
			
			String token=jwtUtils.generateToken(userDto.getUserName());
			userDto.setToken(token);
			return new ResponseEntity<UserDto>(userDto,HttpStatus.OK);
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return  new ResponseEntity<UserDto>(HttpStatus.BAD_REQUEST);
		}
	}
}
