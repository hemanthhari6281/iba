# 🚀 Quick Testing Setup Script

## Import Files to Postman

### Step 1: Import Collection
1. Open Postman
2. Click "Import" button
3. Select `IBA_Banking_API_Collection.postman_collection.json`
4. Collection will be imported with all requests

### Step 2: Import Environment
1. Click on "Environments" in left sidebar
2. Click "Import" 
3. Select `IBA_Banking_Environment.postman_environment.json`
4. Environment will be imported with all variables

### Step 3: Activate Environment
1. Select "IBA Banking API Environment" from the environment dropdown
2. All requests will now use the environment variables

## 🔄 Testing Workflow

### Quick Test Sequence:
1. **Generate Login OTP** → Check email → **Login** → Get JWT token
2. **Get Accounts** → Save account ID
3. **Get Beneficiaries** → Save beneficiary ID  
4. **Generate Transaction OTP** → Check email → **Transfer Money**
5. **Check Transaction History**

### Manual Steps Required:
- Replace `REPLACE_WITH_ACTUAL_OTP` with real OTP from email
- Monitor console logs for saved environment variables
- Check account balance changes after transactions

## 📧 Email Configuration Check

Make sure your Gmail SMTP is working:
```
Test Command: Generate any OTP and check if email arrives
If no email: Check application.properties email settings
```

## 🧪 Advanced Testing

### Collection Runner:
1. Select the entire collection
2. Click "Run Collection"
3. Set iterations and delays
4. Run automated test suite

### Newman CLI (Optional):
```bash
npm install -g newman
newman run IBA_Banking_API_Collection.postman_collection.json -e IBA_Banking_Environment.postman_environment.json
```

## 📊 Success Metrics

✅ All requests return 200 status
✅ JWT tokens are generated and saved
✅ Account balances update correctly  
✅ Transaction history shows new entries
✅ OTP emails are received promptly
✅ All environment variables populated

## 🔧 Troubleshooting

### Common Issues:
- **OTP not received**: Check spam folder, verify SMTP config
- **401 Unauthorized**: Token expired, re-run login sequence
- **500 Error**: Check Spring Boot application logs
- **Variable not saved**: Check Tests tab scripts in requests

### Debug Tips:
- Use Postman Console (View → Show Postman Console)
- Check environment variables panel
- Verify request body JSON format
- Test requests individually before running collection

Your testing setup is now complete! 🎉
