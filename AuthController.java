package com.bloodlife.app.controller;

import com.bloodlife.app.model.User;
import com.bloodlife.app.repository.UserRepository;
import com.bloodlife.app.security.JwtUtil;
import com.bloodlife.app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import com.bloodlife.app.service.UserDetailsServiceImpl;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins="*")
public class AuthController {

    @Autowired private AuthenticationManager authenticationManager;
    @Autowired private JwtUtil jwtUtil;
    @Autowired private UserService userService;
    @Autowired private UserRepository userRepository;
    @Autowired private UserDetailsServiceImpl userDetailsService;

    @PostMapping("/register")
    public User register(@RequestBody Map<String,String> body) {
        User u = new User();
        u.setUsername(body.get("username"));
        u.setPassword(body.get("password"));
        u.setName(body.get("name"));
        u.setPhone(body.get("phone"));
        u.setCity(body.get("city"));
        return userService.registerUser(u, "ROLE_USER");
    }

    @PostMapping("/login")
    public Map<String,String> login(@RequestBody Map<String,String> body) throws Exception {
        String username = body.get("username"), password = body.get("password");
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
        final UserDetails ud = userDetailsService.loadUserByUsername(username);
        final String token = jwtUtil.generateToken(ud.getUsername());
        return Map.of("token", token);
    }
}
