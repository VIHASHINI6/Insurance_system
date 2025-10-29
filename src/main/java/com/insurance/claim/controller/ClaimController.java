package com.insurance.claim.controller;

import com.insurance.claim.entity.Claim;
import com.insurance.claim.entity.Settlement;
import com.insurance.claim.service.ClaimService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/claims")
public class ClaimController {
    private final ClaimService claimService;
    
    public ClaimController(ClaimService claimService) {
        this.claimService = claimService;
    }
    
    @PostMapping
    public ResponseEntity<Claim> submitClaim(@RequestBody Claim claim) {
        return ResponseEntity.ok(claimService.submitClaim(claim));
    }
    
    @PutMapping("/{id}/verify")
    public ResponseEntity<Claim> verifyClaim(@PathVariable Long id, @RequestParam boolean approved) {
        return ResponseEntity.ok(claimService.verifyClaim(id, approved));
    }
    
    @PostMapping("/{id}/settle")
    public ResponseEntity<Settlement> settleClaim(@PathVariable Long id) {
        return ResponseEntity.ok(claimService.settleClaim(id));
    }
    
    @GetMapping("/policy/{policyId}")
    public ResponseEntity<List<Claim>> getPolicyClaims(@PathVariable Long policyId) {
        return ResponseEntity.ok(claimService.getPolicyClaims(policyId));
    }
}
