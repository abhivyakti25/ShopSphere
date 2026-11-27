package com.shopsphere.repository;
import com.shopsphere.entity.*; import org.springframework.data.jpa.repository.JpaRepository;
public interface CartRepository extends JpaRepository<Cart,Long> { java.util.Optional<Cart> findByUserEmail(String email); }
