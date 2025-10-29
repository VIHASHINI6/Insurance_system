# How to Run the Application

## Build and Run

```bash
mvn clean install
mvn spring-boot:run
```

## Application will start on port 8081

- API Base URL: http://localhost:8081/api
- H2 Console: http://localhost:8081/h2-console

## Test the APIs

### 1. Register a User
```bash
curl -X POST http://localhost:8081/api/users/register -H "Content-Type: application/json" -d "{\"username\":\"test_user\",\"password\":\"pass123\",\"email\":\"test@email.com\",\"phone\":\"5555555555\",\"role\":\"POLICYHOLDER\"}"
```

### 2. Create a Policy
```bash
curl -X POST http://localhost:8081/api/policies -H "Content-Type: application/json" -d "{\"policyType\":\"Health\",\"coverageAmount\":100000,\"premium\":5000,\"startDate\":\"2024-01-01\",\"endDate\":\"2025-01-01\",\"status\":\"ACTIVE\",\"user\":{\"id\":1}}"
```

### 3. Submit a Claim
```bash
curl -X POST http://localhost:8081/api/claims -H "Content-Type: application/json" -d "{\"description\":\"Medical treatment\",\"claimAmount\":5000,\"policy\":{\"id\":1}}"
```

### 4. Verify Claim (Approve)
```bash
curl -X PUT "http://localhost:8081/api/claims/1/verify?approved=true"
```

### 5. Settle Claim
```bash
curl -X POST http://localhost:8081/api/claims/1/settle
```

### 6. Get User Policies
```bash
curl http://localhost:8081/api/policies/user/1
```

### 7. Get Policy Claims
```bash
curl http://localhost:8081/api/claims/policy/1
```

## Sample Data

The application comes with pre-loaded data:
- 2 Users (john_doe, admin)
- 2 Policies (Health, Auto)
- 2 Claims

## Troubleshooting

If you get errors:
1. Make sure Java 17+ is installed
2. Make sure Maven is installed
3. Port 8081 should be free
4. Run `mvn clean install` first before `mvn spring-boot:run`
