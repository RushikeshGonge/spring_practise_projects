package com.app.controller;

import java.security.Principal;

import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
	
	public String authorize(Principal principal)
	{
		OAuth2AuthenticationToken token = (OAuth2AuthenticationToken)principal;
		String loggedInUserName = token.getPrincipal().getAttribute("login");
		return loggedInUserName + " logged in successfully...";
	}

}
