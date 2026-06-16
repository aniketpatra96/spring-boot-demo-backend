package com.aniketronics.springsecdemo.service;

import com.aniketronics.springsecdemo.model.User;
import org.jspecify.annotations.NullMarked;
import org.springframework.context.ApplicationContext;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
public class CustomOAuth2UserService
        extends DefaultOAuth2UserService {

    private final ApplicationContext context;

    public CustomOAuth2UserService(ApplicationContext context) {
        this.context = context;
    }

    @Override
    @NullMarked
    public OAuth2User loadUser(
             OAuth2UserRequest userRequest)
            throws OAuth2AuthenticationException {

        OAuth2User user =
                super.loadUser(userRequest);

        String name =
                user.getAttribute("name");

        // save/update user in DB
        UserService userService = context.getBean(UserService.class);
        User existingUser =
                userService.findByUsername(name);

        if (existingUser == null) {
            User newUser = new User();
            newUser.setUsername(name);
            userService.save(newUser);
        }
        return user;
    }
}
