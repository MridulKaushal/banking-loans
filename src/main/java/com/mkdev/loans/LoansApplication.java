package com.mkdev.loans;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@OpenAPIDefinition(
		info = @Info(
				title = "Loans Microservice REST Api documentation",
				description = "MK Loans Microservice REST Api documentation",
				version = "v1",
				contact = @Contact(
				name = "Mridul",
				email = "test@gmail.com",
				url = "https://www.test.com"
				),
				license = @License(
				name = "Apache 2.0",
				url = "https://www.mk.com"
				)
		),
		externalDocs = @ExternalDocumentation(
				description = "MK Loans Microservice external documentation",
				url = "https://www.test.com"
		)
)
public class LoansApplication {

	public static void main(String[] args) {
		SpringApplication.run(LoansApplication.class, args);
	}

}
