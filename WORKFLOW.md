# Claim Processing Workflow

## 1. User Registration Flow
```
User → Register → Create Account → Login
```

## 2. Policy Creation Flow
```
User → Request Policy → Admin Reviews → Policy Created → Policy Active
```

## 3. Claim Submission Flow
```
User → Submit Claim → Generate Claim Number → Fraud Check → Status: SUBMITTED
```

## 4. Claim Verification Flow
```
Admin → Review Claim → Check Documents → Fraud Analysis → Approve/Reject
                                                          ↓
                                                    Status: APPROVED/REJECTED
```

## 5. Claim Settlement Flow
```
Approved Claim → Process Payment → Generate Receipt → Update Status: SETTLED
```

## Status Transitions

### Claim Status Flow
```
SUBMITTED → UNDER_REVIEW → APPROVED → SETTLED
                         ↓
                      REJECTED
```

### Policy Status Flow
```
ACTIVE → EXPIRED
       ↓
    CANCELLED
```

## Fraud Detection Process
```
Claim Submitted
    ↓
Check Amount > Coverage? → YES → Flag Fraud
    ↓ NO
Check Amount > 50000? → YES → Flag for Review
    ↓ NO
Proceed to Verification
```

## Audit Trail
Every action logs:
- Action type (CREATE, UPDATE, VERIFY, SETTLE)
- Entity type and ID
- Performer
- Timestamp
