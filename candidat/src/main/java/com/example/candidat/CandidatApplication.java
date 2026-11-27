package com.example.candidat;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;

@SpringBootApplication
@EnableDiscoveryClient
@OpenAPIDefinition(
		info = @Info(title = "Candidat API", version = "1.0"),
		servers = {
				@Server(url = "http://localhost:8085", description = "Via l'API Gateway"),
				@Server(url = "http://localhost:8081", description = "Accès direct") })
public class CandidatApplication {

	public static void main(String[] args) {
		SpringApplication.run(CandidatApplication.class, args);
	}

	// Un candidat de départ, pour que GET /candidat/1 réponde 200
	@Bean
	CommandLineRunner initData(CandidatRepository repository) {
		return args -> {
			if (repository.count() == 0) {
				Candidat candidat = new Candidat();
				candidat.setNom("Ben Salah");
				candidat.setPrenom("Amine");
				candidat.setEmail("amine.bensalah@example.com");
				repository.save(candidat);
			}
		};
	}

}
