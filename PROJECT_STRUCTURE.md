# Project Structure

```
insurance-claim-system/
│
├── src/main/java/com/insurance/claim/
│   ├── InsuranceClaimApplication.java          # Main Spring Boot Application
│   │
│   ├── entity/                                  # Database Entities
│   │   ├── User.java                           # User entity (POLICYHOLDER/ADMIN)
│   │   ├── Policy.java                         # Insurance policy entity
│   │   ├── Claim.java                          # Claim entity with fraud detection
│   │   ├── Settlement.java                     # Settlement with receipt
│   │   └── AuditLog.java                       # Transaction audit trail
│   │
│   ├── repository/                              # JPA Repositories
│   │   ├── UserRepository.java
│   │   ├── PolicyRepository.java
│   │   ├── ClaimRepository.java
│   │   ├── SettlementRepository.java
│   │   └── AuditLogRepository.java
│   │
│   ├── service/                                 # Business Logic
│   │   ├── UserService.java                    # User management
│   │   ├── PolicyService.java                  # Policy CRUD operations
│   │   ├── ClaimService.java                   # Claim processing workflow
│   │   ├── FraudDetectionService.java          # Fraud analysis
│   │   └── AuditService.java                   # Audit logging
│   │
│   ├── controller/                              # REST API Controllers
│   │   ├── UserController.java                 # User endpoints
│   │   ├── PolicyController.java               # Policy endpoints
│   │   └── ClaimController.java                # Claim endpoints
│   │
│   └── config/                                  # Configuration
│       ├── SecurityConfig.java                 # Spring Security setup
│       └── GlobalExceptionHandler.java         # Error handling
│
├── src/main/resources/
│   ├── application.properties                   # App configuration
│   └── data.sql                                # Sample data
│
├── pom.xml                                      # Maven dependencies
├── README.md                                    # Project documentation
├── ER_DIAGRAM.md                               # Database schema
├── WORKFLOW.md                                 # Process flows
└── test-api.bat                                # API test script
```

## Key Components

### Entities (5)
- User, Policy, Claim, Settlement, AuditLog

### Repositories (5)
- JPA interfaces for database operations

### Services (5)
- Business logic and workflow management

### Controllers (3)
- REST API endpoints

### Configuration (2)
- Security and error handling

## Total Files Created: 25+
- 1 Main Application
- 5 Entities
- 5 Repositories
- 5 Services
- 3 Controllers
- 2 Config files
- 4 Documentation files
- 1 Properties file
- 1 Test script
- 1 POM file
