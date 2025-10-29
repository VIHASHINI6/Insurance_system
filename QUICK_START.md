# Quick Start Guide

## Prerequisites
- Java 17+
- Maven 3.6+

## Steps to Run

### 1. Build the Project
```bash
cd insurance-claim-system
mvn clean install
```

### 2. Run the Application
```bash
mvn spring-boot:run
```

### 3. Access the Application
- API Base URL: http://localhost:8080/api
- H2 Console: http://localhost:8080/h2-console
  - JDBC URL: jdbc:h2:mem:insurancedb
  - Username: sa
  - Password: (leave empty)

## Test the APIs

### Option 1: Use the Test Script
```bash
test-api.bat
```

### Option 2: Manual Testing

#### Register User
```bash
curl -X POST http://localhost:8080/api/users/register ^
-H "Content-Type: application/json" ^
-d "{\"username\":\"john\",\"password\":\"pass123\",\"email\":\"john@email.com\",\"phone\":\"1234567890\",\"role\":\"POLICYHOLDER\"}"
```

#### Create Policy
```bash
curl -X POST http://localhost:8080/api/policies ^
-H "Content-Type: application/json" ^
-d "{\"policyType\":\"Health\",\"coverageAmount\":100000,\"premium\":5000,\"startDate\":\"2024-01-01\",\"endDate\":\"2025-01-01\",\"status\":\"ACTIVE\",\"user\":{\"id\":1}}"
```

#### Submit Claim
```bash
curl -X POST http://localhost:8080/api/claims ^
-H "Content-Type: application/json" ^
-d "{\"description\":\"Medical treatment\",\"claimAmount\":5000,\"policy\":{\"id\":1}}"
```

#### Verify Claim (Approve)
```bash
curl -X PUT "http://localhost:8080/api/claims/1/verify?approved=true"
```

#### Settle Claim
```bash
curl -X POST http://localhost:8080/api/claims/1/settle
```

## Sample Data
The application comes with pre-loaded sample data:
- 2 Users (john_doe, admin)
- 2 Policies (Health, Auto)
- 2 Claims (Medical, Car accident)

## Features Demonstrated
✓ User Registration
✓ Policy Management
✓ Claim Submission
✓ Fraud Detection (automatic)
✓ Claim Verification
✓ Claim Settlement
✓ Audit Trail (automatic)
✓ Error Handling
✓ Security (Basic Auth)

## Troubleshooting
- Port 8080 already in use: Change server.port in application.properties
- Build fails: Ensure Java 17+ and Maven are installed
- Database issues: H2 is in-memory, data resets on restart
