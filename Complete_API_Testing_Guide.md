# 🏦 Complete Internet Banking Application - API Testing Guide

## 📋 Prerequisites
- Spring Boot application running on `http://localhost:8080`
- Postman installed
- Your personal test account: `akshith268@gmail.com`

---

## 🚀 PHASE 1: Setting Up Postman Environment

### Step 1: Create Postman Environment
1. Open Postman
2. Click on "Environments" in the left sidebar
3. Click "Create Environment"
4. Name it: `IBA Banking API`
5. Add these variables:

| Variable Name | Initial Value | Current Value |
|--------------|---------------|---------------|
| `baseUrl` | `http://localhost:8080` | `http://localhost:8080` |
| `authToken` | | |
| `otpId` | | |
| `customerId` | | |
| `accountId` | | |
| `beneficiaryId` | | |

6. Save the environment

---

## 🔐 PHASE 2: Authentication Flow

### Step 2.1: Generate OTP for Login
**Endpoint:** `POST {{baseUrl}}/api/otp/send`

**Headers:**
```
Content-Type: application/json
```

**Body (JSON):**
```json
{
  "email": "akshith268@gmail.com",
  "purpose": "LOGIN"
}
```

**Expected Response:**
```json
{
  "otpId": "550e8400-e29b-41d4-a716-446655440000",
  "message": "OTP sent to akshith268@gmail.com"
}
```

**🔧 Postman Action:**
1. In the **Tests** tab, add this script to save the OTP ID:
```javascript
if (pm.response.code === 200) {
    const response = pm.response.json();
    pm.environment.set("otpId", response.otpId);
    console.log("OTP ID saved:", response.otpId);
}
```

### Step 2.2: Check Your Email
- Go to your Gmail inbox
- Find the OTP email
- Note down the 6-digit OTP code

### Step 2.3: Login with OTP
**Endpoint:** `POST {{baseUrl}}/api/auth/login`

**Headers:**
```
Content-Type: application/json
```

**Body (JSON):**
```json
{
  "email": "akshith268@gmail.com",
  "password": "akshith123",
  "otp": "123456"
}
```
*Replace `123456` with the actual OTP from your email*

**Expected Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "user": {
    "id": "customer-uuid",
    "username": "akshith",
    "email": "akshith268@gmail.com"
  }
}
```

**🔧 Postman Action:**
1. In the **Tests** tab, add this script:
```javascript
if (pm.response.code === 200) {
    const response = pm.response.json();
    pm.environment.set("authToken", response.token);
    pm.environment.set("customerId", response.user.id);
    console.log("JWT Token saved:", response.token);
    console.log("Customer ID saved:", response.user.id);
}
```

---

## 👤 PHASE 3: Account Management

### Step 3.1: Get User Profile
**Endpoint:** `GET {{baseUrl}}/api/auth/profile`

**Headers:**
```
Authorization: Bearer {{authToken}}
```

**Expected Response:**
```json
{
  "id": "customer-uuid",
  "username": "akshith",
  "email": "akshith268@gmail.com",
  "mobile": "+91-9876543210"
}
```

### Step 3.2: Get All Accounts
**Endpoint:** `GET {{baseUrl}}/api/accounts`

**Headers:**
```
Authorization: Bearer {{authToken}}
```

**Expected Response:**
```json
[
  {
    "id": "account-uuid",
    "accountNumber": "1234567890",
    "ifsc": "CTSB0001234",
    "type": "SAVINGS",
    "balance": 50000.0,
    "createdAt": "2025-08-08T10:30:00"
  }
]
```

**🔧 Postman Action:**
```javascript
if (pm.response.code === 200) {
    const accounts = pm.response.json();
    if (accounts.length > 0) {
        pm.environment.set("accountId", accounts[0].id);
        console.log("Account ID saved:", accounts[0].id);
    }
}
```

### Step 3.3: Get Account by ID
**Endpoint:** `GET {{baseUrl}}/api/accounts/{{accountId}}`

**Headers:**
```
Authorization: Bearer {{authToken}}
```

---

## 👥 PHASE 4: Beneficiary Management

### Step 4.1: Get All Beneficiaries
**Endpoint:** `GET {{baseUrl}}/api/beneficiaries`

**Headers:**
```
Authorization: Bearer {{authToken}}
```

**Expected Response:**
```json
[
  {
    "id": "beneficiary-uuid",
    "name": "John Doe",
    "accountNumber": "9876543210",
    "bankName": "CTS Bank",
    "ifscCode": "CTSB0005678"
  }
]
```

**🔧 Postman Action:**
```javascript
if (pm.response.code === 200) {
    const beneficiaries = pm.response.json();
    if (beneficiaries.length > 0) {
        pm.environment.set("beneficiaryId", beneficiaries[0].id);
        console.log("Beneficiary ID saved:", beneficiaries[0].id);
    }
}
```

### Step 4.2: Add New Beneficiary
**Endpoint:** `POST {{baseUrl}}/api/beneficiaries`

**Headers:**
```
Authorization: Bearer {{authToken}}
Content-Type: application/json
```

**Body (JSON):**
```json
{
  "name": "Test Beneficiary",
  "accountNumber": "1111222233",
  "bankName": "CTS Bank",
  "ifscCode": "CTSB0001111"
}
```

---

## 💸 PHASE 5: Intra-Bank Transactions

### Step 5.1: Generate OTP for Transaction
**Endpoint:** `POST {{baseUrl}}/api/otp/send`

**Headers:**
```
Authorization: Bearer {{authToken}}
Content-Type: application/json
```

**Body (JSON):**
```json
{
  "email": "akshith268@gmail.com",
  "purpose": "TRANSACTION"
}
```

**🔧 Postman Action:**
```javascript
if (pm.response.code === 200) {
    const response = pm.response.json();
    pm.environment.set("transactionOtpId", response.otpId);
    console.log("Transaction OTP ID saved:", response.otpId);
}
```

### Step 5.2: Perform Intra-Bank Transfer
**Endpoint:** `POST {{baseUrl}}/api/transactions/intra-bank`

**Headers:**
```
Authorization: Bearer {{authToken}}
Content-Type: application/json
```

**Body (JSON):**
```json
{
  "customerId": "{{customerId}}",
  "beneficiaryId": "{{beneficiaryId}}",
  "amount": 1000.0,
  "validateOtpRequest": {
    "otpId": "{{transactionOtpId}}",
    "otpCode": "123456"
  }
}
```
*Replace `123456` with actual OTP from email*

**Expected Response:**
```json
{
  "id": "transaction-uuid",
  "customerId": "customer-uuid",
  "beneficiaryId": "beneficiary-uuid",
  "fromAccount": "1234567890",
  "toAccount": "9876543210",
  "amount": 1000.0,
  "status": "SUCCESS",
  "initiatedAt": "2025-08-08T11:30:00",
  "completedAt": "2025-08-08T11:30:01"
}
```

### Step 5.3: Get Transaction History
**Endpoint:** `GET {{baseUrl}}/api/transactions/intra-bank/user/{{customerId}}`

**Headers:**
```
Authorization: Bearer {{authToken}}
```

---

## 🏛️ PHASE 6: Inter-Bank Transactions

### Step 6.1: Generate OTP for Inter-Bank Transaction
*Same as Step 5.1*

### Step 6.2: Initiate Inter-Bank Transfer
**Endpoint:** `POST {{baseUrl}}/api/transactions/inter-bank`

**Headers:**
```
Authorization: Bearer {{authToken}}
Content-Type: application/json
```

**Body (JSON):**
```json
{
  "customerId": "{{customerId}}",
  "beneficiaryId": "{{beneficiaryId}}",
  "amount": 2000.0,
  "type": "RTGS",
  "validateOtpRequest": {
    "otpId": "{{transactionOtpId}}",
    "otpCode": "123456"
  }
}
```

**Expected Response:**
```json
{
  "id": "inter-transaction-uuid",
  "customerId": "customer-uuid",
  "beneficiaryId": "beneficiary-uuid",
  "fromAccount": "1234567890",
  "toAccount": "9876543210",
  "amount": 2000.0,
  "status": "PENDING",
  "transactionType": "RTGS",
  "initiatedAt": "2025-08-08T11:45:00"
}
```

**🔧 Postman Action:**
```javascript
if (pm.response.code === 200) {
    const response = pm.response.json();
    pm.environment.set("interTransactionId", response.id);
    console.log("Inter-Bank Transaction ID saved:", response.id);
}
```

### Step 6.3: Complete Inter-Bank Transaction
**Endpoint:** `POST {{baseUrl}}/api/transactions/inter-bank/{{interTransactionId}}/complete`

**Headers:**
```
Authorization: Bearer {{authToken}}
```

### Step 6.4: Get All Inter-Bank Transactions
**Endpoint:** `GET {{baseUrl}}/api/transactions/inter-bank`

**Headers:**
```
Authorization: Bearer {{authToken}}
```

---

## 🔧 PHASE 7: Advanced Testing Scenarios

### Test Case 1: Invalid OTP
Try login with wrong OTP code to test error handling.

### Test Case 2: Insufficient Balance
Try transferring more money than available balance.

### Test Case 3: Invalid Beneficiary
Try transaction with non-existent beneficiary ID.

### Test Case 4: Expired Token
Wait for token to expire and test protected endpoints.

### Test Case 5: Concurrent OTP Requests
Generate multiple OTPs and test validation.

---

## 📊 PHASE 8: Collection Runner

### Create Postman Collection
1. Save all requests in a collection called "IBA Banking API Tests"
2. Use Collection Runner to execute all tests in sequence
3. Set up data files for multiple test scenarios

### Environment Variables Summary
After complete testing, your environment should have:
- ✅ `authToken` - JWT token for authorization
- ✅ `customerId` - Your user ID
- ✅ `accountId` - Your account ID  
- ✅ `beneficiaryId` - Test beneficiary ID
- ✅ `otpId` - Current OTP ID
- ✅ `transactionOtpId` - Transaction OTP ID
- ✅ `interTransactionId` - Inter-bank transaction ID

---

## 🚨 Troubleshooting

### Common Issues:
1. **401 Unauthorized**: Token expired, re-login
2. **400 Bad Request**: Check request body format
3. **500 Internal Server Error**: Check application logs
4. **OTP Not Received**: Check spam folder, verify email configuration

### Success Indicators:
- ✅ OTP emails received
- ✅ JWT tokens generated
- ✅ Account balance updates
- ✅ Transaction history shows transfers
- ✅ All API responses return expected data

---

## 🎯 Next Steps
1. Test error scenarios
2. Performance testing with multiple users
3. Security testing with invalid tokens
4. Load testing with Collection Runner
5. API documentation with examples

Your Internet Banking Application is now fully tested and ready for production! 🎉
