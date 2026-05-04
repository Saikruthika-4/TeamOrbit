package com.example.backend.repository;

import com.example.backend.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import jakarta.annotation.PostConstruct;

@Repository
public class EmployeeRepository {

    private final Map<String, Employee> employeesByEmail = new ConcurrentHashMap<>();
    private final Map<Long, Employee> employeesById = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    @PostConstruct
    public void initAdmin() {
        Employee admin = new Employee(null, "Admin Saikruthika", "saikruthika42@gmail.com", "kruthika_4", "ADMIN");
        save(admin);
    }

    public Employee save(Employee employee) {
        if (employee.getId() == null) {
            employee.setId(idCounter.getAndIncrement());
        }
        employeesByEmail.put(employee.getEmail().toLowerCase(), employee);
        employeesById.put(employee.getId(), employee);
        return employee;
    }

    public Optional<Employee> findByEmail(String email) {
        return Optional.ofNullable(employeesByEmail.get(email.toLowerCase()));
    }

    public Optional<Employee> findById(Long id) {
        return Optional.ofNullable(employeesById.get(id));
    }

    public List<Employee> findAll() {
        return new ArrayList<>(employeesById.values());
    }
}
