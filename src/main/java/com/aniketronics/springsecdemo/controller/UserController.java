package com.aniketronics.springsecdemo.controller;

import com.aniketronics.springsecdemo.model.Token;
import com.aniketronics.springsecdemo.model.User;
import com.aniketronics.springsecdemo.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
class UserController {

    private final UserService userService;

    UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("register")
    public ResponseEntity<User> register(@RequestBody User user) {
        return new ResponseEntity<>(userService.save(user), HttpStatus.CREATED);
    }

    @PostMapping("login")
    public ResponseEntity<Token> login(@RequestBody User user) {
        Token tokenObj = userService.login(user);
        if(tokenObj.token() == null){
            return new ResponseEntity<>(
                    tokenObj,
                    HttpStatus.UNAUTHORIZED
            );
        }
        return new ResponseEntity<>(tokenObj,HttpStatus.OK);
    }
}
