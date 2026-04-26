package com.cnss.contentieux_service.repository;

import com.cnss.contentieux_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // هذه الدالة ستبحث عن المستخدم في Oracle تلقائياً
    Optional<User> findByUsername(String username);
}