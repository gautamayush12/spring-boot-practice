package com.ayush.springbootmaster.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ayush.springbootmaster.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}