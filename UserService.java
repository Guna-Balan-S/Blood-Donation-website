package com.bloodlife.app.service;

import com.bloodlife.app.model.User;
import com.bloodlife.app.model.Role;
import com.bloodlife.app.repository.UserRepository;
import com.bloodlife.app.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class UserService {
    @Autowired private UserRepository userRepository;
    @Autowired private RoleRepository roleRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    public User registerUser(User user, String roleName) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Role role = roleRepository.findByName(roleName).orElseGet(() -> roleRepository.save(new Role(roleName)));
        user.setRoles(new HashSet<>(Arrays.asList(role)));
        return userRepository.save(user);
    }
}
