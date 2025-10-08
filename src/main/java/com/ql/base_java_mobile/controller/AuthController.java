package com.ql.base_java_mobile.controller;

import com.ql.base_java_mobile.payload.*;
import com.ql.base_java_mobile.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/generate-otp")
    public ResponseEntity<ApiResponse> generateOtp(@RequestBody @Valid OtpGenerateRequest generateOtp) {
        OtpGenerateResponse otpGenerateResponse = authService.generateOtp(generateOtp);
        return new ResponseEntity<>(ApiResponse.builder().status(true).code(210).data(otpGenerateResponse).build(),HttpStatus.OK);
    }

    @PostMapping("/validate-otp")
    public ResponseEntity<ApiResponse> validateOtp(@RequestBody @Valid OtpValidateRequest validateOtp) {
        OtpValidateResponse otpValidateResponse = authService.validateOtp(validateOtp);
        return new ResponseEntity<>(ApiResponse.builder().status(true).code(211).data(otpValidateResponse).build(),HttpStatus.OK);
    }

}
