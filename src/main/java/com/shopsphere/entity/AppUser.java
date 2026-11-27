package com.shopsphere.entity;
import jakarta.persistence.*;
@Entity @Table(name="users")
public class AppUser {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(unique=true,nullable=false) private String email;
 @Column(nullable=false) private String name,password;
 @Enumerated(EnumType.STRING) private Role role=Role.CUSTOMER;
 public Long getId(){return id;} public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getPassword(){return password;} public void setPassword(String v){password=v;}
 public Role getRole(){return role;} public void setRole(Role v){role=v;}
}
