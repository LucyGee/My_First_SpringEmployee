package com.lucy.employee;

import com.lucy.employee.model.Employee;
import com.lucy.employee.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final EmployeeRepository repository;

    public DataLoader(EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        repository.save(new Employee(null,"Lucy","lucy@co.com","Engineering",95000.0,6));
        repository.save(new Employee(null,"Alice","alice@co.com","Engineering",112000.0,8));
        repository.save(new Employee(null,"Bob","bob@co.com","Marketing",78000.0,3));
        repository.save(new Employee(null,"Anna","anna@co.com","Marketing",85000.0,7));
        repository.save(new Employee(null,"John","john@co.com","HR",72000.0,2));
        repository.save(new Employee(null,"Maxwell","maxwell@co.com","HR",91000.0,9));
        repository.save(new Employee(null,"Grace","grace@co.com","Engineering",105000.0,5));
        System.out.println("✅ Test data loaded!");
    }
}