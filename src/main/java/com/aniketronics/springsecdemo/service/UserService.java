package com.aniketronics.springsecdemo.service;

import com.aniketronics.springsecdemo.config.SecurityConfig;
import com.aniketronics.springsecdemo.model.Token;
import com.aniketronics.springsecdemo.model.User;
import com.aniketronics.springsecdemo.repo.UserRepo;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final SecurityConfig config;
    private final UserRepo repo;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UserService(
            UserRepo repo,
            AuthenticationManager authenticationManager,
            SecurityConfig config,
            JwtService jwtService
    ) {
        this.repo = repo;
        this.config = config;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public User save(User user) {
        user.setPassword(config.bCryptPasswordEncoder().encode(user.getPassword()));
        return repo.save(user);
    }

    public Token login(User user) {
          Authentication authentication = authenticationManager
                  .authenticate(
                          new UsernamePasswordAuthenticationToken(
                                  user.getUsername(),
                                  user.getPassword()
                          ));
          if(authentication.isAuthenticated()) {
              String token = jwtService.generateToken(user.getUsername());
              return new Token(token, null);
          }else{
              return new Token(null, "Invalid Credentials!!");
          }
    }

    public User findByUsername(String username) {
        return repo.findByUsername(username);
    }
}
