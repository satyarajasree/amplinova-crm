package com.amplinova.crm.auth;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtService jwtService;

    @Autowired
    private CustomUserDetailsService userDetailsService;


    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // 🔹 1. Get Authorization header
        final String authHeader = request.getHeader("Authorization");

        String token = null;
        String username = null;

        // 🔹 2. Check "Bearer <token>" format
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);

            // Check blacklist
            if (jwtService.isTokenBlacklisted(token)) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Token invalidated. Please login again.");
                return;
            }

            try {
                username = jwtService.extractUsername(token);
            } catch (Exception ex) {
                System.out.println("Invalid JWT: " + ex.getMessage());
            }
        }

        // 🔹 3. If username exists & user is not authenticated yet
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            UserDetails userDetails = userDetailsService.loadUserByUsername(username);

            // 🔹 4. Validate token
            if (jwtService.validateToken(token, userDetails)) {

                // Set authentication in context
                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities() // includes ROLE + PERMISSIONS
                        );

                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // 🔹 5. Set SecurityContext
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        // 🔹 6. Continue request flow
        filterChain.doFilter(request, response);
    }
}
