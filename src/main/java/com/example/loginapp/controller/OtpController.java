package com.example.loginapp.controller;

import com.example.loginapp.service.OtpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class OtpController {

    @Autowired
    private OtpService otpService;

    /**
     * POST /api/auth/send-otp
     * Body: { "phone": "+919876543210" }
     */
    @PostMapping("/send-otp")
    public ResponseEntity<Map<String,String>> sendOtp(@RequestBody Map<String,String> body) {
        String phone = body.get("phone");
        if (phone == null || phone.isBlank())
            return ResponseEntity.badRequest()
                .body(Map.of("status","FAILURE","message","Phone number is required"));
        try {
            otpService.sendOtp(phone.trim());
            return ResponseEntity.ok(Map.of("status","SUCCESS","message","OTP sent to " + phone));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(Map.of("status","FAILURE","message", e.getMessage()));
        }
    }

    /**
     * POST /api/auth/verify-otp
     * Body: { "phone": "+919876543210", "code": "123456" }
     */
    @PostMapping("/verify-otp")
    public ResponseEntity<Map<String,String>> verifyOtp(@RequestBody Map<String,String> body) {
        String phone = body.get("phone");
        String code  = body.get("code");
        if (phone == null || code == null)
            return ResponseEntity.badRequest()
                .body(Map.of("status","FAILURE","message","Phone and code are required"));
        try {
            boolean valid = otpService.verifyOtp(phone.trim(), code.trim());
            if (valid)
                return ResponseEntity.ok(Map.of("status","SUCCESS","message","Phone verified"));
            return ResponseEntity.badRequest()
                .body(Map.of("status","FAILURE","message","Invalid or expired OTP"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(Map.of("status","FAILURE","message", e.getMessage()));
        }
    }
}
