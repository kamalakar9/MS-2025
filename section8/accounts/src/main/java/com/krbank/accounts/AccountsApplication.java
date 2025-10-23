package com.krbank.accounts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import com.krbank.accounts.dto.AccountsContactInfoDto;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;


@EnableFeignClients
@EnableConfigurationProperties(value = {AccountsContactInfoDto.class})
@SpringBootApplication
/*@ComponentScans({ @ComponentScan("com.krbank.accounts.controller") })
@EnableJpaRepositories("com.krbank.accounts.repository")
@EntityScan("com.krbank.accounts.model")*/
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@OpenAPIDefinition(
		info = @Info(
				title = "Accounts microservice REST API Documentation",
				description = "EazyBank Accounts microservice REST API Documentation",
				version = "v1",
				contact = @Contact(
						name = "John Seena",
						email = "developer@krbank.com",
						url = "https://www.krbank.com"
				),
				license = @License(
						name = "Apache 2.0",
						url = "https://www.krbank.com"
				)
		),
		externalDocs = @ExternalDocumentation(
				description =  "KRBank Accounts microservice REST API Documentation",
				url = "https://www.krbank.com/swagger-ui.html"
		)
)
public class AccountsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountsApplication.class, args);
	}

}
