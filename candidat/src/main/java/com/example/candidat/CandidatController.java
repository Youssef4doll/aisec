package com.example.candidat;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/candidats")
public class CandidatController {

	private final CandidatRepository repository;

	@Value("${server.port}")
	private String port;

	public CandidatController(CandidatRepository repository) {
		this.repository = repository;
	}

	@GetMapping("/hello")
	public String hello() {
		return "Hello from Candidat (port " + port + ")";
	}

	@GetMapping
	public List<Candidat> findAll() {
		return repository.findAll();
	}

	@PostMapping
	public Candidat create(@RequestBody Candidat candidat) {
		return repository.save(candidat);
	}

}
