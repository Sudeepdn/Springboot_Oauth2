package com.example.demo.Springsecurity.service;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.Springsecurity.model.Employee;
import com.example.demo.Springsecurity.repository.EmployeeRepository;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;
    private final PasswordEncoder passwordEncoder;

    public EmployeeService(EmployeeRepository repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Employee> getall() {
        return repo.findAll();
    }

    public Employee getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Employee save(Employee employee) {
        if (employee.getPassword() != null && !employee.getPassword().isBlank()) {
             if (!employee.getPassword().startsWith("$2a$")) {
                 employee.setPassword(passwordEncoder.encode(employee.getPassword()));
            }
        }
        return repo.save(employee);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
    
    public List<Employee> sortbyname() {
    	return repo.findAll(Sort.by("name"));
		
	}
}
