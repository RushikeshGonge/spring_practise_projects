package com.app;


import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
 
@OpenAPIDefinition(info = @Info(
 
		title = "This is employee management system", 
		description = "This app helps us to create, update, fetch the employee details", 
		version = "1.0", 
		contact = @Contact(
				name = "Rushikesh", 
				email = "ram@zensar.com")
 
)
 
)

public class MyConfig {

}
