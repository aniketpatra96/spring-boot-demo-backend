package com.aniketronics.springsecdemo.service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class OAuth2SuccessHandler
        implements AuthenticationSuccessHandler {

    private final JwtService jwtService;

    public OAuth2SuccessHandler(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication)
            throws IOException {

        OAuth2User user =
                (OAuth2User) authentication.getPrincipal();

        assert user != null;
        String name = user.getAttribute("name");

        String token = jwtService.generateToken(name);

        response.setContentType("application/json");

        response.getWriter().write(
                "{\"token\":\"" + token + "\"}"
        );
        response.sendRedirect(
                "http://localhost:3000/oauth-success?token=" + token
        );
    }
}
