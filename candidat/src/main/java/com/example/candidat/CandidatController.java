package com.example.candidat;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/candidat")
@Tag(name = "Candidat", description = "Gestion des candidats")
public class CandidatController {

	private final CandidatRepository repository;

	@Value("${server.port}")
	private String port;

	public CandidatController(CandidatRepository repository) {
		this.repository = repository;
	}

	@Operation(summary = "Indiquer quelle instance répond")
	@GetMapping("/hello")
	public String hello() {
		return "Hello from Candidat (port " + port + ")";
	}

	@Operation(summary = "Lister les candidats")
	@GetMapping
	public List<Candidat> findAll() {
		return repository.findAll();
	}

	@Operation(summary = "Récupérer un candidat par ID")
	@ApiResponse(responseCode = "200", description = "Candidat trouvé")
	@ApiResponse(responseCode = "404", description = "Candidat introuvable")
	@GetMapping("/{id}")
	public ResponseEntity<Candidat> getCandidat(@PathVariable Long id) {
		return ResponseEntity.of(repository.findById(id));
	}

	@Operation(summary = "Créer un candidat")
	@PostMapping
	public Candidat create(@RequestBody Candidat candidat) {
		return repository.save(candidat);
	}

}
