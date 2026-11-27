package com.shopsphere.controller;
import com.shopsphere.dto.Requests.*;import com.shopsphere.entity.*;import com.shopsphere.service.ShopService;
import jakarta.validation.Valid;import org.springframework.web.bind.annotation.*;import org.springframework.security.core.Authentication;import java.util.*;
@RestController @RequestMapping("/api") public class ApiController {
 private final ShopService s;public ApiController(ShopService s){this.s=s;}
 @PostMapping("/auth/register") public Auth register(@Valid @RequestBody Register r){return s.register(r);}
 @PostMapping("/auth/login") public Auth login(@Valid @RequestBody Login r){return s.login(r);}
 @GetMapping("/products") public List<Product> products(){return s.products();}
 @GetMapping("/products/{id}") public Product product(@PathVariable Long id){return s.product(id);}
 @PostMapping("/admin/categories") public Category category(@Valid @RequestBody CategoryInput r){return s.addCategory(r);}
 @GetMapping("/categories") public List<Category> categories(){return s.categories();}
 @PostMapping("/admin/products") public Product add(@Valid @RequestBody ProductInput r){return s.addProduct(r);}
 @PutMapping("/admin/products/{id}") public Product update(@PathVariable Long id,@Valid @RequestBody ProductInput r){return s.updateProduct(id,r);}
 @DeleteMapping("/admin/products/{id}") public void delete(@PathVariable Long id){s.deleteProduct(id);}
 @GetMapping("/cart") public Cart cart(Authentication a){return s.getCart(a.getName());}
 @PostMapping("/cart/items") public Cart addCart(Authentication a,@Valid @RequestBody CartInput r){return s.addCart(a.getName(),r);}
 @DeleteMapping("/cart/items/{id}") public Cart remove(Authentication a,@PathVariable Long id){return s.removeCart(a.getName(),id);}
 @PostMapping("/orders") public CustomerOrder order(Authentication a){return s.placeOrder(a.getName());}
 @GetMapping("/orders/my") public List<CustomerOrder> my(Authentication a){return s.myOrders(a.getName());}
 @GetMapping("/orders/admin") public List<CustomerOrder> all(){return s.allOrders();}
 @PatchMapping("/orders/admin/{id}/status") public CustomerOrder status(@PathVariable Long id,@RequestParam String value){return s.updateStatus(id,value.toUpperCase());}
}
