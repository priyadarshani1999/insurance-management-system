package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.example.demo.response.dto.PolicyResponse;
import com.example.demo.security.config.FeignConfig;

@FeignClient(name = "policy-service", url = "${policy.service.url}", configuration = FeignConfig.class)
public interface PolicyClient {
	@GetMapping("/getPolicyById/{id}")
	PolicyResponse getPolicyById(@PathVariable("id") String id);
}
