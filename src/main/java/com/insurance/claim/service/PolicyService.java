package com.insurance.claim.service;

import com.insurance.claim.entity.Policy;
import com.insurance.claim.repository.PolicyRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class PolicyService {
    private final PolicyRepository policyRepository;
    private final AuditService auditService;
    
    public PolicyService(PolicyRepository policyRepository, AuditService auditService) {
        this.policyRepository = policyRepository;
        this.auditService = auditService;
    }
    
    public Policy createPolicy(Policy policy) {
        policy.setPolicyNumber("POL-" + UUID.randomUUID().toString().substring(0, 8));
        Policy saved = policyRepository.save(policy);
        auditService.log("CREATE", "Policy", saved.getId(), policy.getUser().getUsername());
        return saved;
    }
    
    public Policy updatePolicy(Long id, Policy policy) {
        Policy existing = policyRepository.findById(id).orElseThrow();
        existing.setStatus(policy.getStatus());
        existing.setEndDate(policy.getEndDate());
        Policy updated = policyRepository.save(existing);
        auditService.log("UPDATE", "Policy", id, "system");
        return updated;
    }
    
    public List<Policy> getUserPolicies(Long userId) {
        return policyRepository.findByUserId(userId);
    }
}
