package com.ql.base_java_mobile.payload;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OtpValidateRequest {
    @NotBlank(message = "Country code must not be blank.")
    @Pattern(regexp = "^\\+[1-9][0-9]{0,2}$", message = "must be '+' followed by 1 to 3 digits.")
    private String countryCode;

    @NotBlank(message = "Phone number must not be blank.")
    @Pattern(regexp = "^[0-9]{1,12}$", message = "must be 1 to 12 digits.")
    private String phoneNumber;

    @Pattern(regexp = "^[0-9]{6}$", message = "must be exactly 6 digits.")
    private String otpCode;
}
