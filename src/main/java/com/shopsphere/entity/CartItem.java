package com.shopsphere.entity;
import jakarta.persistence.*;
@Entity public class CartItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Cart cart; @ManyToOne(optional=false) private Product product;
 private Integer quantity;
 public Long getId(){return id;} public Cart getCart(){return cart;} public void setCart(Cart v){cart=v;}
 public Product getProduct(){return product;} public void setProduct(Product v){product=v;}
 public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){quantity=v;}
}
