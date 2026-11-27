package com.shopsphere.repository;
import com.shopsphere.entity.*; import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<AppUser,Long> { AppUser findByEmail(String email); boolean existsByEmail(String email); }
