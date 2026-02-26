package com.ayush.springbootmaster.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.ayush.springbootmaster.entity.Employee;
import com.ayush.springbootmaster.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<Employee> getAll() {
        return repository.findAll();
    }

    public Employee save(Employee emp) {
        return repository.save(emp);
    }

    public Employee getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}