package com.dairydash.dairydash_ai.common.health;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/health")
public class HealthController {
	@GetMapping
	public HealthResponse checkHealth() {
		return new HealthResponse("UP", "dairy dash Api Running Successfully!!!");
	}
	
	
}
