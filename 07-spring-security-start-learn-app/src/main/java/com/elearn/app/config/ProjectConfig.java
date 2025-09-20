package com.elearn.app.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;

@Configuration
@OpenAPIDefinition(
		info = @Info(
				title = "Streaming App Backend",
				description = "Created At Localhost",
				version ="1.0",
				contact = @Contact(
						name  = "Team",
						email = "teamstream@gmail.com",
						url ="stream.app.in"
						)
		)
		
)

@SecurityScheme(
		name ="jwtScheme",
		type = SecuritySchemeType.HTTP,
		scheme =  "bearer",
		bearerFormat = "JWT"
		)
public class ProjectConfig {
	
	@Bean
	 ModelMapper modelMapper() {
		return new ModelMapper();
	}

}
