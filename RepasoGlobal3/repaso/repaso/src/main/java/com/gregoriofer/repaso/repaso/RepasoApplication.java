package com.gregoriofer.repaso.repaso;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(title = "Repaso general", version = "1.0", description = "Repaso global acceso a datos"))
public class RepasoApplication {

	public static void main(String[] args) {
		SpringApplication.run(RepasoApplication.class, args);
	}

}
