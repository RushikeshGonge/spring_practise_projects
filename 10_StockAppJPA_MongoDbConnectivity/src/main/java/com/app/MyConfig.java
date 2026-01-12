package com.app;


import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
 
@OpenAPIDefinition(info = @Info(
 
		title = "This is stock management system", 
		description = "This app helps us to create, update, fetch the stock details", 
		version = "1.0", 
		contact = @Contact(
				name = "Ram", 
				email = "ram@zensar.com")
 
)
 
)

public class MyConfig {

}
