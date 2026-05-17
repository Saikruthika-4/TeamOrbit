package com.example.backend.config;

import com.example.backend.model.Employee;
import com.example.backend.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class ProjectDataInitializer {

    @Bean
    public CommandLineRunner initData(EmployeeRepository repository, PasswordEncoder passwordEncoder) {
        return args -> {
            try {
                if (repository.findByEmail("saikruthika42@gmail.com").isEmpty()) {
                    Employee admin = new Employee();
                    admin.setName("Kruthika");
                    admin.setEmail("saikruthika42@gmail.com");
                    admin.setPassword(passwordEncoder.encode("kruthi123"));
                    admin.setRole("ADMIN");
                    admin.setDepartment("Developer");
                    admin.setProjectName("Futurion");
                    admin.setTeamLeadName("Kruthika");
                    admin.setTeamSize("4");
                    admin.setBondPeriod("Permanent");
                    admin.setEmployeeIdCode("TO-ADMIN-01");
                    repository.save(admin);
                    System.out.println("Admin user seeded: saikruthika42@gmail.com / kruthi123");
                }
            } catch (Exception e) {
                System.err.println("Error seeding admin data: " + e.getMessage());
            }
        };
    }
}
