package com.insurance.claim.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Claim {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String claimNumber;
    private String description;
    private Double claimAmount;
    private LocalDateTime submittedAt = LocalDateTime.now();
    @Enumerated(EnumType.STRING)
    private Status status;
    private Boolean fraudFlag = false;
    private String fraudReason;
    @ManyToOne
    @JoinColumn(name = "policy_id")
    private Policy policy;
    
    public enum Status { SUBMITTED, UNDER_REVIEW, APPROVED, REJECTED, SETTLED }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getClaimNumber() { return claimNumber; }
    public void setClaimNumber(String claimNumber) { this.claimNumber = claimNumber; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Double getClaimAmount() { return claimAmount; }
    public void setClaimAmount(Double claimAmount) { this.claimAmount = claimAmount; }
    public LocalDateTime getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(LocalDateTime submittedAt) { this.submittedAt = submittedAt; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public Boolean getFraudFlag() { return fraudFlag; }
    public void setFraudFlag(Boolean fraudFlag) { this.fraudFlag = fraudFlag; }
    public String getFraudReason() { return fraudReason; }
    public void setFraudReason(String fraudReason) { this.fraudReason = fraudReason; }
    public Policy getPolicy() { return policy; }
    public void setPolicy(Policy policy) { this.policy = policy; }
}
