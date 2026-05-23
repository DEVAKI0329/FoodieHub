package com.example.demowithswiggy1.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.demowithswiggy1.dao.*;
import com.example.demowithswiggy1.model.*;
@RestController

public class AuthController {

@Autowired
UserRepo r;
@Autowired
PasswordEncoder e;

@PostMapping("/register")
public User register(@RequestBody User user) {
    user.setPassword(e.encode(user.getPassword()));
    return r.save(user);
}

	
	
}