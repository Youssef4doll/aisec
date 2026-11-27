package com.example.job;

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
		info = @Info(title = "Job API", version = "1.0"),
		servers = {
				@Server(url = "http://localhost:8085", description = "Via l'API Gateway"),
				@Server(url = "http://localhost:8082", description = "Accès direct") })
public class JobApplication {

	public static void main(String[] args) {
		SpringApplication.run(JobApplication.class, args);
	}

	// Une offre de départ, pour que GET /jobs/1 réponde 200
	@Bean
	CommandLineRunner initData(JobRepository repository) {
		return args -> {
			if (repository.count() == 0) {
				Job job = new Job();
				job.setTitre("Développeur Java");
				job.setService("Informatique");
				job.setEtat(true);
				repository.save(job);
			}
		};
	}

}
