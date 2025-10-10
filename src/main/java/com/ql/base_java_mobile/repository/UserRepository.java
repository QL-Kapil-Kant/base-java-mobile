package com.ql.base_java_mobile.repository;

import com.ql.base_java_mobile.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
