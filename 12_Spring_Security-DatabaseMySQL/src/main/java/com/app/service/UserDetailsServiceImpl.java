package com.app.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.app.entity.UserEntity;
import com.app.repo.UserRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService
{
	@Autowired
	UserRepository userRepo;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		System.out.println("Loading the user details...");
		UserEntity userEntity = userRepo.findByUserName(username);
		if(userEntity == null)
		{
			throw new RuntimeException("No user found with userName : " + username);
		}
		else
		{
			//ROLE_ADMIN, ROLE_MANAGER, ROLE_CLERK, ROLE_ACCOUTANT
			
			List<SimpleGrantedAuthority> grantedAuthorities = new ArrayList<>();
			String roles = userEntity.getRoles();
			
			String role[] = roles.split(",");
			
			for(String r : role)
			{
				SimpleGrantedAuthority sg = new SimpleGrantedAuthority(r);
				grantedAuthorities.add(sg);
			}
			
			User user = new User(userEntity.getUserName(), passwordEncoder.encode(userEntity.getPassword()), grantedAuthorities);
			return user;
			
		}
		
	}
}
