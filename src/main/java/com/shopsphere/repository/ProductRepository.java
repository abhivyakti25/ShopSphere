package com.shopsphere.repository;
import com.shopsphere.entity.*; import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductRepository extends JpaRepository<Product,Long> {  }
