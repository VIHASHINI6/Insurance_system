@echo off
echo ========================================
echo Insurance Claim System - API Testing
echo ========================================
echo.

echo 1. Register New User
curl -X POST http://localhost:8081/api/users/register -H "Content-Type: application/json" -d "{\"username\":\"test_user\",\"password\":\"pass123\",\"email\":\"test@email.com\",\"phone\":\"5555555555\",\"role\":\"POLICYHOLDER\"}"
echo.
echo.

echo 2. Create Policy
curl -X POST http://localhost:8081/api/policies -H "Content-Type: application/json" -d "{\"policyType\":\"Life\",\"coverageAmount\":200000,\"premium\":10000,\"startDate\":\"2024-01-01\",\"endDate\":\"2025-01-01\",\"status\":\"ACTIVE\",\"user\":{\"id\":1}}"
echo.
echo.

echo 3. Submit Claim
curl -X POST http://localhost:8081/api/claims -H "Content-Type: application/json" -d "{\"description\":\"Emergency surgery\",\"claimAmount\":15000,\"policy\":{\"id\":1}}"
echo.
echo.

echo 4. Get User Policies
curl http://localhost:8081/api/policies/user/1
echo.
echo.

echo 5. Get Policy Claims
curl http://localhost:8081/api/claims/policy/1
echo.
echo.

echo Testing Complete!
pause
