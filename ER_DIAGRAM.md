# ER Diagram

```
┌─────────────────┐
│     USERS       │
├─────────────────┤
│ PK id           │
│    username     │
│    password     │
│    email        │
│    phone        │
│    role         │
│    createdAt    │
└────────┬────────┘
         │
         │ 1:N
         │
┌────────▼────────┐
│     POLICY      │
├─────────────────┤
│ PK id           │
│    policyNumber │
│    policyType   │
│    coverageAmt  │
│    premium      │
│    startDate    │
│    endDate      │
│    status       │
│ FK user_id      │
└────────┬────────┘
         │
         │ 1:N
         │
┌────────▼────────┐
│     CLAIM       │
├─────────────────┤
│ PK id           │
│    claimNumber  │
│    description  │
│    claimAmount  │
│    submittedAt  │
│    status       │
│    fraudFlag    │
│    fraudReason  │
│ FK policy_id    │
└────────┬────────┘
         │
         │ 1:1
         │
┌────────▼────────┐
│   SETTLEMENT    │
├─────────────────┤
│ PK id           │
│    receiptNo    │
│    settledAmt   │
│    settledAt    │
│    paymentMethod│
│ FK claim_id     │
└─────────────────┘

┌─────────────────┐
│   AUDIT_LOG     │
├─────────────────┤
│ PK id           │
│    action       │
│    entityType   │
│    entityId     │
│    performedBy  │
│    timestamp    │
│    details      │
└─────────────────┘
```

## Relationships
- User → Policy (One-to-Many)
- Policy → Claim (One-to-Many)
- Claim → Settlement (One-to-One)
- AuditLog (Independent tracking table)
