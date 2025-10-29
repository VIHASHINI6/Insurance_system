package com.insurance.claim.service;

import com.insurance.claim.entity.Claim;
import org.springframework.stereotype.Service;

@Service
public class FraudDetectionService {
    
    public void checkFraud(Claim claim) {
        if (claim.getClaimAmount() > claim.getPolicy().getCoverageAmount()) {
            claim.setFraudFlag(true);
            claim.setFraudReason("Claim exceeds coverage");
        }
        if (claim.getClaimAmount() > 50000) {
            claim.setFraudFlag(true);
            claim.setFraudReason("High value claim - requires verification");
        }
    }
}
