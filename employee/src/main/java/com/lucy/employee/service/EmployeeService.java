package com.lucy.employee.service;

import com.lucy.employee.model.Employee;
import com.lucy.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    // constructor injection — the recommended way
    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Optional<Employee> getEmployeeById(Long id) {
        return repository.findById(id);
    }

    public Employee createEmployee(Employee employee) {
        return repository.save(employee);
    }

    public Employee updateEmployee(Long id, Employee updated) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setName(updated.getName());
                    existing.setEmail(updated.getEmail());
                    existing.setDepartment(updated.getDepartment());
                    existing.setSalary(updated.getSalary());
                    existing.setYearsOfExperience(updated.getYearsOfExperience());
                    return repository.save(existing);
                })
                .orElseThrow(() ->
                        new RuntimeException("Employee not found with id: " + id));
    }

    public void deleteEmployee(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Employee not found with id: " + id);
        }
        repository.deleteById(id);
    }

    public List<Employee> getByDepartment(String department) {
        return repository.findByDepartment(department);
    }

    // your stream pipelines from Week 2 — now inside a real API
    public Optional<Employee> getHighestPaid() {
        return repository.findAll().stream()
                .max(Comparator.comparingDouble(Employee::getSalary));
    }

    public double getTotalSalaryBill() {
        return repository.findAll().stream()
                .mapToDouble(Employee::getSalary)
                .sum();
    }

    public List <Employee> getExperiencedEmployees(int years){
        return repository.findByYearsOfExperienceGreaterThanEqual(years).stream()
                .sorted(Comparator.comparing(Employee::getSalary)).collect(Collectors.toList());
    }

    public Map<String, Double> getAverageSalaryByDepartment(){
        return repository.findAll().stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.averagingDouble(Employee::getSalary)));
    }

}