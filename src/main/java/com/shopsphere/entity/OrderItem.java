package com.shopsphere.entity;
import jakarta.persistence.*; import java.math.BigDecimal;
@Entity public class OrderItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private CustomerOrder order; @ManyToOne(optional=false) private Product product;
 private Integer quantity; private BigDecimal price;
 public Long getId(){return id;} public CustomerOrder getOrder(){return order;} public void setOrder(CustomerOrder v){order=v;}
 public Product getProduct(){return product;} public void setProduct(Product v){product=v;}
 public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){quantity=v;}
 public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
}
