package com.ql.base_java_mobile.service;

import com.ql.base_java_mobile.payload.OtpGenerateRequest;
import com.ql.base_java_mobile.payload.OtpGenerateResponse;
import com.ql.base_java_mobile.payload.OtpValidateRequest;
import com.ql.base_java_mobile.payload.OtpValidateResponse;

public interface AuthService {

    OtpGenerateResponse generateOtp(OtpGenerateRequest generateOtp);

    OtpValidateResponse validateOtp(OtpValidateRequest otpValidateRequest);

    String testAuthentication();

}
