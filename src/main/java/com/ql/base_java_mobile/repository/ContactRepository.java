package com.ql.base_java_mobile.repository;

import com.ql.base_java_mobile.model.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ContactRepository extends JpaRepository<Contact, Long> {

    Optional<Contact> findByCountryCodeAndPhoneNumber(String countryCode, String phoneNumber);

}
