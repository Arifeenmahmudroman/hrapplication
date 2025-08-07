package com.example.hrapplication.crudimportEmployee;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository repo;

    public List<Employee> listAll() {
        return repo.findAll();
    }

    public Employee getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Employee save(Employee emp) {
        return repo.save(emp);
    }

    public void deleteById(Long id) {
        repo.deleteById(id);
    }

    public List<Employee> findByFirstName(String name) {
        return repo.findByFirstnameContainingIgnoreCase(name);
    }

    public void importFromXML(List<Employee> employees) {
        repo.saveAll(employees);
    }
}

