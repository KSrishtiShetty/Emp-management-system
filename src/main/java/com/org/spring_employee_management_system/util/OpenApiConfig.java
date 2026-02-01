package com.org.spring_employee_management_system.util;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {
	
@Bean
public OpenAPI api()
{
	return new OpenAPI()
			.info(new Info()
					.title("Employee-management-system")
					.version("4.0.1")
					);
 }
}
