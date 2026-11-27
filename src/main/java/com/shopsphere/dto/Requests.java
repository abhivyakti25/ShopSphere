package com.shopsphere.dto;
import jakarta.validation.constraints.*; import java.math.BigDecimal;
public class Requests {
 public record Register(@NotBlank String name,@Email @NotBlank String email,@Size(min=6) String password){}
 public record Login(@Email @NotBlank String email,@NotBlank String password){}
 public record Auth(String token,String name,String email,String role){}
 public record CategoryInput(@NotBlank String name,String description){}
 public record ProductInput(@NotBlank String name,String description,@NotNull @DecimalMin("0.01") BigDecimal price,@NotNull @Min(0) Integer stock,@NotNull Long categoryId){}
 public record CartInput(@NotNull Long productId,@NotNull @Min(1) Integer quantity){}
}
