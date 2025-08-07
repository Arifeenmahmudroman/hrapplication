package com.example.hrapplication.crudimportEmployee;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByFirstnameContainingIgnoreCase(String firstname);
}

