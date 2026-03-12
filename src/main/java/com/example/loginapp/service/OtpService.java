package com.example.loginapp.service;

import com.twilio.Twilio;
import com.twilio.rest.verify.v2.service.Verification;
import com.twilio.rest.verify.v2.service.VerificationCheck;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

@Service
public class OtpService {

    // These values come from application.properties
    @Value("${twilio.account.sid}")
    private String accountSid;

    @Value("${twilio.auth.token}")
    private String authToken;

    // This is your Twilio Verify Service SID (starts with VA...)
    @Value("${twilio.verify.service.sid}")
    private String verifyServiceSid;

    @PostConstruct
    public void init() {
        Twilio.init(accountSid, authToken);
    }

    /**
     * Sends OTP to the given phone number via Twilio Verify.
     * Phone must include country code: +919876543210
     */
    public void sendOtp(String phoneNumber) {
        Verification.creator(verifyServiceSid, phoneNumber, "sms").create();
    }

    /**
     * Verifies the OTP code entered by user.
     * Returns true if correct, false if wrong/expired.
     */
    public boolean verifyOtp(String phoneNumber, String code) {
        VerificationCheck check = VerificationCheck.creator(verifyServiceSid)
            .setTo(phoneNumber)
            .setCode(code)
            .create();
        return "approved".equals(check.getStatus());
    }
}
