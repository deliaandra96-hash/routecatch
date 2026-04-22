package com.routecatch;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(title = "OpenApi for Route Catch Online (CBO)", version = "1.0", description = "API's for managing a route"))
public class RouteCatchApplication {

	public static void main(String[] args) {
		SpringApplication.run(RouteCatchApplication.class, args);
	}

}
