package com.example.demo.Springsecurity.controller;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Springsecurity.model.Employee;
import com.example.demo.Springsecurity.service.EmployeeService;

@Controller
public class EmployeeController {

    private final EmployeeService service;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping("/employees")
    public String listEmployees(Model model) {
        model.addAttribute("employees", service.getall());
        return "index";
    }

    @GetMapping("/employees/new")
    public String showCreateForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "create";
    }

    @PostMapping("/employees/save")
    public String saveEmployee(@ModelAttribute("employee") Employee employee) {
        if (employee.getPassword() != null && !employee.getPassword().isEmpty()) {
            employee.setPassword(passwordEncoder.encode(employee.getPassword()));
        }
        if (employee.getRole() == null || employee.getRole().isEmpty()) {
            employee.setRole("ROLE_USER");
        }
        service.save(employee);
        return "redirect:/employees";
    }

    @GetMapping("/employees/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Employee emp = service.getById(id);
        model.addAttribute("employee", emp);
        return "create"; 
    }


    @PostMapping("/employees/update/{id}")
    public String updateEmployee(@PathVariable("id") Long id, @ModelAttribute("employee") Employee employee) {
        Employee existing = service.getById(id);

        existing.setName(employee.getName());
        existing.setEmail(employee.getEmail());
        existing.setDepartment(employee.getDepartment());

        if (employee.getPassword() != null && !employee.getPassword().isEmpty()) {
            existing.setPassword(passwordEncoder.encode(employee.getPassword()));
        }

        if (employee.getRole() != null && !employee.getRole().isEmpty()) {
            existing.setRole(employee.getRole());
        }

        service.save(existing);
        return "redirect:/employees";
    }

    @GetMapping("/employees/delete/{id}")
    public String deleteEmployee(@PathVariable("id") Long id) {
        service.delete(id);
        return "redirect:/employees";
    }
    
    @GetMapping("/login")
    public String login (){ 
    	return "login";
    	
    }
}
