package com.ql.base_java_mobile.payload;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OtpValidateResponse {
    private String token;
}
