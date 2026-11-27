package com.shopsphere.security;
import com.shopsphere.repository.UserRepository; import org.springframework.stereotype.Service; import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority; import java.util.List;
@Service public class UserDetailsServiceImpl implements UserDetailsService {
 private final UserRepository repo; public UserDetailsServiceImpl(UserRepository r){repo=r;}
 public UserDetails loadUserByUsername(String email){var u=repo.findByEmail(email);if(u==null)throw new UsernameNotFoundException(email);
 return new org.springframework.security.core.userdetails.User(u.getEmail(),u.getPassword(),List.of(new SimpleGrantedAuthority("ROLE_"+u.getRole())));}
}
