package com.insurance.claim.service;

import com.insurance.claim.entity.Claim;
import com.insurance.claim.entity.Policy;
import com.insurance.claim.entity.Settlement;
import com.insurance.claim.repository.ClaimRepository;
import com.insurance.claim.repository.PolicyRepository;
import com.insurance.claim.repository.SettlementRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class ClaimService {
    private final ClaimRepository claimRepository;
    private final SettlementRepository settlementRepository;
    private final FraudDetectionService fraudDetectionService;
    private final AuditService auditService;
    private final PolicyRepository policyRepository;
    
    public ClaimService(ClaimRepository claimRepository, SettlementRepository settlementRepository,
                       FraudDetectionService fraudDetectionService, AuditService auditService,
                       PolicyRepository policyRepository) {
        this.claimRepository = claimRepository;
        this.settlementRepository = settlementRepository;
        this.fraudDetectionService = fraudDetectionService;
        this.auditService = auditService;
        this.policyRepository = policyRepository;
    }
    
    public Claim submitClaim(Claim claim) {
        Policy policy = policyRepository.findById(claim.getPolicy().getId()).orElseThrow();
        claim.setPolicy(policy);
        claim.setClaimNumber("CLM-" + UUID.randomUUID().toString().substring(0, 8));
        claim.setStatus(Claim.Status.SUBMITTED);
        fraudDetectionService.checkFraud(claim);
        Claim saved = claimRepository.save(claim);
        auditService.log("CREATE", "Claim", saved.getId(), "user");
        return saved;
    }
    
    public Claim verifyClaim(Long id, boolean approved) {
        Claim claim = claimRepository.findById(id).orElseThrow();
        claim.setStatus(approved ? Claim.Status.APPROVED : Claim.Status.REJECTED);
        Claim updated = claimRepository.save(claim);
        auditService.log("VERIFY", "Claim", id, "admin");
        return updated;
    }
    
    public Settlement settleClaim(Long claimId) {
        Claim claim = claimRepository.findById(claimId).orElseThrow();
        claim.setStatus(Claim.Status.SETTLED);
        claimRepository.save(claim);
        
        Settlement settlement = new Settlement();
        settlement.setClaim(claim);
        settlement.setSettledAmount(claim.getClaimAmount());
        settlement.setReceiptNumber("RCP-" + UUID.randomUUID().toString().substring(0, 8));
        settlement.setPaymentMethod("Bank Transfer");
        Settlement saved = settlementRepository.save(settlement);
        auditService.log("SETTLE", "Claim", claimId, "admin");
        return saved;
    }
    
    public List<Claim> getPolicyClaims(Long policyId) {
        return claimRepository.findByPolicyId(policyId);
    }
}
