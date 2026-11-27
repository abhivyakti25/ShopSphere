package com.shopsphere.repository;
import com.shopsphere.entity.*; import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderRepository extends JpaRepository<CustomerOrder,Long> { java.util.List<CustomerOrder> findByUserEmailOrderByCreatedAtDesc(String email); }
