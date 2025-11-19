package com.amplinova.crm.auth;

import com.amplinova.crm.entity.Permission;
import com.amplinova.crm.entity.User;
import com.amplinova.crm.enums.Roles;
import com.amplinova.crm.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        Set<GrantedAuthority> authorities = new HashSet<>();

        // Admin has all permissions
        if (user.getRole().getName() == Roles.ADMIN) {
            authorities.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
            authorities.add(new SimpleGrantedAuthority("*")); // wildcard for all access
        } else {
            // Add role as authority
            authorities.add(new SimpleGrantedAuthority("ROLE_" + user.getRole().getName().name()));

            // Add assigned permissions
            for (Permission perm : user.getRole().getPermissions()) {
                authorities.add(new SimpleGrantedAuthority(perm.getName()));
            }
        }

        return new UserPrincipal(user, authorities);
    }
}

