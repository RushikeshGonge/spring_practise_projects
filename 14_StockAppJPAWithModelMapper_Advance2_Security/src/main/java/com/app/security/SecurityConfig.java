package com.app.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.app.utils.JwtAuthFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Autowired
	UserDetailsService detailsService;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@Bean
	public DaoAuthenticationProvider getDaoAuthenticationProvider()
	{
		DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
		daoAuthenticationProvider.setUserDetailsService(detailsService);
		daoAuthenticationProvider.setPasswordEncoder(passwordEncoder);
		return daoAuthenticationProvider;
	}
	
	@Bean
	public AuthenticationManager getAuthenticationManager(AuthenticationConfiguration cfg) throws Exception
	{
		return cfg.getAuthenticationManager();
	}
	
	@Autowired
	JwtAuthFilter jwtFilter;
	
	@Bean
	public SecurityFilterChain authorise(HttpSecurity httpSecurity) throws Exception {
		httpSecurity.csrf(csrf->csrf.disable())
		.authorizeHttpRequests(auth->{
			auth.requestMatchers("/stockapp/private/addStock","/stockapp/private/addAllStock","/stockapp/private/removeStock","/stockapp/private/removeAllStock","/stockapp/private/updateStock").hasRole("ADMIN")
			.requestMatchers("/swagger-ui/**","/v3/api-docs/**","/user/authenticate","/stockapp/public/**").permitAll();
			auth.anyRequest().authenticated();
			
			
		}).addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
		return httpSecurity.build();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
