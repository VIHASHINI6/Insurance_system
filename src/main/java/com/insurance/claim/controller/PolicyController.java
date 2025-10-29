package com.insurance.claim.controller;

import com.insurance.claim.entity.Policy;
import com.insurance.claim.service.PolicyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/policies")
public class PolicyController {
    private final PolicyService policyService;
    
    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }
    
    @PostMapping
    public ResponseEntity<Policy> createPolicy(@RequestBody Policy policy) {
        return ResponseEntity.ok(policyService.createPolicy(policy));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Policy> updatePolicy(@PathVariable Long id, @RequestBody Policy policy) {
        return ResponseEntity.ok(policyService.updatePolicy(id, policy));
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Policy>> getUserPolicies(@PathVariable Long userId) {
        return ResponseEntity.ok(policyService.getUserPolicies(userId));
    }
}
