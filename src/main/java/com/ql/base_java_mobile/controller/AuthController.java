package com.ql.base_java_mobile.controller;

import com.ql.base_java_mobile.payload.*;
import com.ql.base_java_mobile.service.AuthService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@Slf4j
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
        return new ResponseEntity<>(ApiResponse.builder().status(true).code(210).data(otpGenerateResponse).build(), HttpStatus.OK);
    }

    @PostMapping("/validate-otp")
    public ResponseEntity<ApiResponse> validateOtp(@RequestBody @Valid OtpValidateRequest validateOtp) {
        OtpValidateResponse otpValidateResponse = authService.validateOtp(validateOtp);
        return new ResponseEntity<>(ApiResponse.builder().status(true).code(211).data(otpValidateResponse).build(), HttpStatus.OK);
    }

    @GetMapping("/test")
    public ResponseEntity<ApiResponse> testAuthentication(@AuthenticationPrincipal UserDetails userDetails, Authentication authentication) {
        log.info("UserDetails object is: {}", userDetails);
        log.info("Authentication object is: {}", authentication);
        String response = authService.testAuthentication();
        return new ResponseEntity<>(ApiResponse.builder().status(true).code(212).data(response).build(), HttpStatus.OK);
    }

}
