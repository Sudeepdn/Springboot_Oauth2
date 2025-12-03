package com.example.demo.Springsecurity.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.Springsecurity.model.Employee;
import com.example.demo.Springsecurity.repository.EmployeeRepository;

@Service
public class CustomEmployeeDetailService implements UserDetailsService {

    @Autowired
    private EmployeeRepository repository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Employee emp = repository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return User.builder()
                .username(emp.getEmail())
                .password(emp.getPassword())
                .roles(emp.getRole().replace("ROLE_", ""))
                .build();
    }
}
