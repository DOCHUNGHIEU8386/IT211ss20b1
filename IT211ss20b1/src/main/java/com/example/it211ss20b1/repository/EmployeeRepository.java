package com.example.it211ss20b1.repository;

import com.example.it211ss20b1.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployeeRepository
        extends JpaRepository<Employee,Long> {

    Optional<Employee> findByUsername(String username);
}