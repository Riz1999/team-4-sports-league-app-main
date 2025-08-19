package com.creditsafe.sportsleague.sports_league.authentication;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {
        // Iterate roles
        for (GrantedAuthority authority : authentication.getAuthorities()) {
            if ("ROLE_ADMIN".equals(authority.getAuthority())) {
                // Redirect user to admin dashboard if user has ROLE_ADMIN
                response.sendRedirect("/admin/dashboard");
                return;
            } else if ("ROLE_USER".equals(authority.getAuthority())) {
                // Redirect user to profile page if user has ROLE_ADMIN
                response.sendRedirect("/profile");
                return;
            }
        }
    }
}

