package com.example.job;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

	private final JobRepository repository;

	@Value("${server.port}")
	private String port;

	public JobController(JobRepository repository) {
		this.repository = repository;
	}

	@GetMapping("/hello")
	public String hello() {
		return "Hello from Job (port " + port + ")";
	}

	@GetMapping
	public List<Job> findAll() {
		return repository.findAll();
	}

	@PostMapping
	public Job create(@RequestBody Job job) {
		return repository.save(job);
	}

}
