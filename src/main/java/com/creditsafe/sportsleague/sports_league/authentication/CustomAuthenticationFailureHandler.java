package com.creditsafe.sportsleague.sports_league.authentication;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CustomAuthenticationFailureHandler implements AuthenticationFailureHandler {

    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response,
                                        AuthenticationException exception) throws IOException, ServletException {

        String errorMessage = "Invalid email or password";

        if (exception instanceof BadCredentialsException) {
            errorMessage = "Invalid email or password";
        }

        request.getSession().setAttribute("loginError", errorMessage);
        
        String email = request.getParameter("email");

        response.sendRedirect("/auth?error=true&email=" + email);
    }
}
