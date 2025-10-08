package com.ql.base_java_mobile.repository;

import com.ql.base_java_mobile.model.Contact;
import com.ql.base_java_mobile.model.Otp;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OtpRepository extends JpaRepository<Otp, Long> {

    Optional<Otp> findByContact(Contact contact);

}
