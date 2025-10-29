package com.insurance.claim.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Settlement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String receiptNumber;
    private Double settledAmount;
    private LocalDateTime settledAt = LocalDateTime.now();
    private String paymentMethod;
    @OneToOne
    @JoinColumn(name = "claim_id")
    private Claim claim;
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getReceiptNumber() { return receiptNumber; }
    public void setReceiptNumber(String receiptNumber) { this.receiptNumber = receiptNumber; }
    public Double getSettledAmount() { return settledAmount; }
    public void setSettledAmount(Double settledAmount) { this.settledAmount = settledAmount; }
    public LocalDateTime getSettledAt() { return settledAt; }
    public void setSettledAt(LocalDateTime settledAt) { this.settledAt = settledAt; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public Claim getClaim() { return claim; }
    public void setClaim(Claim claim) { this.claim = claim; }
}
