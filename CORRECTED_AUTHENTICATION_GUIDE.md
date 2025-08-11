# 🔐 IBA Banking API - Complete Authentication Testing Guide

## 🚨 IMPORTANT FIXES IDENTIFIED

### ❌ Issues Found:
1. **Wrong Password**: You were using incorrect password for user 'akshith'
2. **Missing OTP Flow**: Need to get OTP ID before login
3. **Incomplete Email Information**: Email only contains OTP code, not the ID

### ✅ Correct Information:
- **Username**: `akshith`
- **Password**: `password` (as per sample_data.sql)
- **Email**: `akshith268@gmail.com`
- **User ID**: `550e8400-e29b-41d4-a716-446655440004`

---

## 🔄 CORRECTED AUTHENTICATION FLOW

### Step 1: 📧 Send OTP Request
```http
POST {{base_url}}/api/otp/send
Content-Type: application/json

{
    "email": "{{test_email}}",
    "purpose": "LOGIN"
}
```

**Expected Response:**
```json
{
    "otpId": "xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx",
    "message": "OTP sent to akshith268@gmail.com"
}
```

**📝 Action Required:**
1. Copy the `otpId` from response
2. Set `otp_id` environment variable in Postman
3. Check your email for 6-digit OTP code
4. Set `otp_code` environment variable in Postman

### Step 2: 🔐 Login with OTP
```http
POST {{base_url}}/api/auth/login
Content-Type: application/json

{
    "username": "{{test_username}}",
    "password": "{{test_password}}",
    "validateOtpRequest": {
        "otpId": "{{otp_id}}",
        "otpCode": "{{otp_code}}"
    }
}
```

**Expected Response:**
```json
{
    "isSuccess": true,
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "message": "Login successful"
}
```

### Step 3: 🔧 Set Auth Token
**Postman Test Script (add to login request):**
```javascript
pm.test("Login successful", function () {
    var jsonData = pm.response.json();
    pm.expect(jsonData.isSuccess).to.eql(true);
    
    if (jsonData.token) {
        pm.environment.set("auth_token", jsonData.token);
        console.log("Auth token set successfully");
    }
});
```

---

## 🧪 TESTING CHECKLIST

### ✅ Pre-Login Tests (No Auth Required)
- [ ] **Health Check**: `GET /api/health` (if available)
- [ ] **Send OTP**: `POST /api/otp/send` ✅
- [ ] **Register User**: `POST /api/auth/register` (if needed)

### ✅ Authentication Tests
- [ ] **Login**: `POST /api/auth/login` ✅
- [ ] **Token Validation**: Check token is set in environment

### ✅ Account Management (Auth Required)
- [ ] **Get User Accounts**: `GET /api/accounts/user/{{user_id}}`
- [ ] **Get Account Balance**: `GET /api/accounts/{{account_number}}/balance`
- [ ] **Get Account Details**: `GET /api/accounts/{{account_number}}`

### ✅ Beneficiary Management
- [ ] **Get User Beneficiaries**: `GET /api/beneficiaries/user/{{user_id}}`
- [ ] **Add Beneficiary**: `POST /api/beneficiaries`
- [ ] **Update Beneficiary**: `PUT /api/beneficiaries/{id}`
- [ ] **Delete Beneficiary**: `DELETE /api/beneficiaries/{id}`

### ✅ Transaction Tests
- [ ] **Intra Bank Transfer**: `POST /api/transactions/intra-bank`
- [ ] **Inter Bank Transfer**: `POST /api/transactions/inter-bank`
- [ ] **Get Transaction History**: `GET /api/transactions/user/{{user_id}}`
- [ ] **Get Transaction Details**: `GET /api/transactions/{id}`

---

## 🐛 TROUBLESHOOTING

### "Invalid password" Error
- ✅ **Fixed**: Use password "password" for user 'akshith'

### "OTP validation failed" Error
- ✅ **Fixed**: Get OTP ID from send-otp response
- Check OTP ID format (should be UUID)
- Verify OTP code from email (6 digits)
- Ensure OTP hasn't expired (5 minutes)
- Make sure OTP hasn't been used already

### Missing OTP ID in Email
- ✅ **Expected**: Email only contains OTP code
- Get OTP ID from `/api/otp/send` response
- Store OTP ID in Postman environment variable

### Token Issues
- Ensure auth token is properly set after login
- Check token format (JWT should start with "eyJ")
- Verify Authorization header: `Bearer {{auth_token}}`

---

## 📋 SAMPLE DATA REFERENCE

### Test Users Available:
1. **akshith** - akshith268@gmail.com (Your test user)
2. **john_doe** - john.doe@email.com
3. **jane_smith** - jane.smith@email.com
4. **bob_wilson** - bob.wilson@email.com

**All users have password: "password"**

### Test Accounts:
- akshith: Account 1234567893 (Balance: ₹125,000)
- john_doe: Account 1234567890 (Balance: ₹50,000)
- jane_smith: Account 1234567891 (Balance: ₹75,000)
- bob_wilson: Account 1234567892 (Balance: ₹100,000)

---

## 🚀 NEXT STEPS

1. **Import Corrected Environment**: Use `IBA_Corrected_Postman_Environment.json`
2. **Start Application**: Ensure Spring Boot app is running on port 8080
3. **Test OTP Flow**: Start with send-otp → get OTP from email → login
4. **Proceed with APIs**: Once authenticated, test all banking operations

---

**🎯 Ready to test! Start with Step 1 above.**
