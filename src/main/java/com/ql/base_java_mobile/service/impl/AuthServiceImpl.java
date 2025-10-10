package com.ql.base_java_mobile.service.impl;

import com.ql.base_java_mobile.exception.BaseApplicationException;
import com.ql.base_java_mobile.exception.ContactNotFoundException;
import com.ql.base_java_mobile.exception.InvalidOtpException;
import com.ql.base_java_mobile.exception.OtpNotFoundException;
import com.ql.base_java_mobile.jwt.JwtUtil;
import com.ql.base_java_mobile.model.Contact;
import com.ql.base_java_mobile.model.Otp;
import com.ql.base_java_mobile.model.Role;
import com.ql.base_java_mobile.model.User;
import com.ql.base_java_mobile.payload.OtpGenerateRequest;
import com.ql.base_java_mobile.payload.OtpGenerateResponse;
import com.ql.base_java_mobile.payload.OtpValidateRequest;
import com.ql.base_java_mobile.payload.OtpValidateResponse;
import com.ql.base_java_mobile.repository.ContactRepository;
import com.ql.base_java_mobile.repository.OtpRepository;
import com.ql.base_java_mobile.repository.UserRepository;
import com.ql.base_java_mobile.service.AuthService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final OtpRepository otpRepository;
    private final ContactRepository contactRepository;
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(OtpRepository otpRepository, ContactRepository contactRepository, UserRepository userRepository, JwtUtil jwtUtil) {
        this.otpRepository = otpRepository;
        this.contactRepository = contactRepository;
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public OtpGenerateResponse generateOtp(OtpGenerateRequest generateOtp) {

        try {

            Optional<Contact> contactOpt = contactRepository.findByCountryCodeAndPhoneNumber(generateOtp.getCountryCode(), generateOtp.getPhoneNumber());

            Contact contact = contactOpt.orElseGet(() -> {
                Contact newContact = new Contact();
                newContact.setCountryCode(generateOtp.getCountryCode());
                newContact.setPhoneNumber(generateOtp.getPhoneNumber());

                return contactRepository.save(newContact);
            });

            String otpCode = String.format("%06d", new Random().nextInt(999999));

            Optional<Otp> existingOtpOpt = otpRepository.findByContact(contact);

            Otp otp = existingOtpOpt.orElseGet(Otp::new);
            otp.setOtpCode(otpCode);
            otp.setContact(contact);

            otpRepository.save(otp);

            return OtpGenerateResponse.builder().otp(otp.getOtpCode()).build();

        } catch (BaseApplicationException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new RuntimeException("Failed to generate OTP", ex);
        }

    }

    @Override
    public OtpValidateResponse validateOtp(OtpValidateRequest validateOtp) {

        try {

            Contact contact = contactRepository.findByCountryCodeAndPhoneNumber(validateOtp.getCountryCode(), validateOtp.getPhoneNumber()).orElseThrow(() -> new ContactNotFoundException("Contact not found", 411));
            Otp otp = otpRepository.findByContact(contact).orElseThrow(() -> new OtpNotFoundException("Otp not found.", 412));

            if (!otp.getOtpCode().equals(validateOtp.getOtpCode())) {
                throw new InvalidOtpException("Invalid Otp.", 410);
            }

            User user = contact.getUser();

            if (user == null || !contact.isEnabled()) {

                if (user != null) {
                    userRepository.delete(user);
                }

                User newUser = new User();

                newUser.setContact(contact);
                newUser.setEmail("dummy_email@example.com");
                newUser.setFirstName("First");
                newUser.setLastName("Last");
                newUser.setRole(Role.ROLE_USER);

                contact.setUser(newUser);
                contact.setEnabled(true);
                user = userRepository.save(newUser);
                contactRepository.save(contact);

            }

            otpRepository.delete(otp);

            String jwtToken = jwtUtil.generateToken(user.getId().toString());

            return OtpValidateResponse.builder().token(jwtToken).build();

        } catch (BaseApplicationException ex) {
            throw ex;
        } catch (Exception ex) {
            log.error("Error occurred while validating otp: {}", ex.getMessage());
            throw new RuntimeException("Otp validation failed", ex);
        }
    }

    @Override
    public String testAuthentication() {
        return "success";
    }
}
