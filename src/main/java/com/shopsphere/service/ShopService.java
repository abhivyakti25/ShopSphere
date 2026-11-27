package com.shopsphere.service;
import com.shopsphere.dto.Requests.*; import com.shopsphere.entity.*; import com.shopsphere.repository.*;
import com.shopsphere.security.JwtService; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder; import java.math.BigDecimal; import java.util.*;
@Service public class ShopService {
 private final UserRepository users; private final CategoryRepository cats; private final ProductRepository products; private final CartRepository carts; private final OrderRepository orders; private final PasswordEncoder encoder; private final JwtService jwt;
 public ShopService(UserRepository u,CategoryRepository c,ProductRepository p,CartRepository ca,OrderRepository o,PasswordEncoder e,JwtService j){users=u;cats=c;products=p;carts=ca;orders=o;encoder=e;jwt=j;}
 public Auth register(Register r){if(users.existsByEmail(r.email()))throw new IllegalArgumentException("Email already registered");AppUser u=new AppUser();u.setName(r.name());u.setEmail(r.email());u.setPassword(encoder.encode(r.password()));users.save(u);return auth(u);}
 public Auth login(Login r){AppUser u=users.findByEmail(r.email());if(u==null||!encoder.matches(r.password(),u.getPassword()))throw new IllegalArgumentException("Invalid email or password");return auth(u);}
 private Auth auth(AppUser u){return new Auth(jwt.create(u.getEmail(),u.getRole().name()),u.getName(),u.getEmail(),u.getRole().name());}
 public List<Product> products(){return products.findAll();}
 public Product product(Long id){return products.findById(id).orElseThrow(()->new IllegalArgumentException("Product not found"));}
 public Category category(Long id){return cats.findById(id).orElseThrow(()->new IllegalArgumentException("Category not found"));}
 public Category addCategory(CategoryInput r){Category c=new Category();c.setName(r.name());c.setDescription(r.description());return cats.save(c);}
 public List<Category> categories(){return cats.findAll();}
 public Product addProduct(ProductInput r){Product p=new Product();fill(p,r);return products.save(p);}
 public Product updateProduct(Long id,ProductInput r){Product p=product(id);fill(p,r);return products.save(p);}
 private void fill(Product p,ProductInput r){p.setName(r.name());p.setDescription(r.description());p.setPrice(r.price());p.setStock(r.stock());p.setCategory(category(r.categoryId()));}
 public void deleteProduct(Long id){products.delete(product(id));}
 private Cart cart(String email){return carts.findByUserEmail(email).orElseGet(()->{Cart c=new Cart();c.setUser(users.findByEmail(email));return carts.save(c);});}
 public Cart getCart(String email){return cart(email);}
 @Transactional public Cart addCart(String email,CartInput r){Cart c=cart(email);Product p=product(r.productId());if(p.getStock()<r.quantity())throw new IllegalArgumentException("Not enough stock");
 CartItem item=c.getItems().stream().filter(i->i.getProduct().getId().equals(p.getId())).findFirst().orElse(null);
 if(item==null){item=new CartItem();item.setCart(c);item.setProduct(p);item.setQuantity(r.quantity());c.getItems().add(item);}else item.setQuantity(item.getQuantity()+r.quantity());return carts.save(c);}
 @Transactional public Cart removeCart(String email,Long id){Cart c=cart(email);CartItem item=c.getItems().stream().filter(i->i.getId().equals(id)).findFirst().orElseThrow(()->new IllegalArgumentException("Cart item not found"));c.getItems().remove(item);return carts.save(c);}
 @Transactional public CustomerOrder placeOrder(String email){Cart c=carts.findByUserEmail(email).orElseThrow(()->new IllegalArgumentException("Cart is empty"));if(c.getItems().isEmpty())throw new IllegalArgumentException("Cart is empty");
 CustomerOrder o=new CustomerOrder();o.setUser(c.getUser());BigDecimal total=BigDecimal.ZERO;
 for(CartItem ci:c.getItems()){Product p=product(ci.getProduct().getId());if(p.getStock()<ci.getQuantity())throw new IllegalArgumentException("Insufficient stock: "+p.getName());p.setStock(p.getStock()-ci.getQuantity());products.save(p);
 OrderItem oi=new OrderItem();oi.setOrder(o);oi.setProduct(p);oi.setQuantity(ci.getQuantity());oi.setPrice(p.getPrice());o.getItems().add(oi);total=total.add(p.getPrice().multiply(BigDecimal.valueOf(ci.getQuantity())));}
 o.setTotalAmount(total);CustomerOrder saved=orders.save(o);c.getItems().clear();carts.save(c);return saved;}
 public List<CustomerOrder> myOrders(String email){return orders.findByUserEmailOrderByCreatedAtDesc(email);}
 public List<CustomerOrder> allOrders(){return orders.findAll();}
 public CustomerOrder updateStatus(Long id,String status){CustomerOrder o=orders.findById(id).orElseThrow(()->new IllegalArgumentException("Order not found"));if(!List.of("PLACED","PROCESSING","SHIPPED","DELIVERED","CANCELLED").contains(status))throw new IllegalArgumentException("Invalid status");o.setStatus(status);return orders.save(o);}
}
