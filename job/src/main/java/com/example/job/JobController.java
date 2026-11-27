package com.example.job;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/jobs")
@Tag(name = "Job", description = "Gestion des offres d'emploi")
public class JobController {

	private final JobRepository repository;

	@Value("${server.port}")
	private String port;

	public JobController(JobRepository repository) {
		this.repository = repository;
	}

	@Operation(summary = "Indiquer quelle instance répond")
	@GetMapping("/hello")
	public String hello() {
		return "Hello from Job (port " + port + ")";
	}

	@Operation(summary = "Lister les offres")
	@GetMapping
	public List<Job> findAll() {
		return repository.findAll();
	}

	@Operation(summary = "Récupérer une offre par ID")
	@ApiResponse(responseCode = "200", description = "Offre trouvée")
	@ApiResponse(responseCode = "404", description = "Offre introuvable")
	@GetMapping("/{id}")
	public ResponseEntity<Job> getJob(@PathVariable Long id) {
		return ResponseEntity.of(repository.findById(id));
	}

	@Operation(summary = "Créer une offre")
	@PostMapping
	public Job create(@RequestBody Job job) {
		return repository.save(job);
	}

}
