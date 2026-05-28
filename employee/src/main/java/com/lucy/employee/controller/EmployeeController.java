package com.lucy.employee.controller;

import com.lucy.employee.model.Employee;
import com.lucy.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController                      // this class handles HTTP requests
@RequestMapping("/api/employees")    // base URL for all endpoints
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // GET /api/employees
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        return ResponseEntity.ok(service.getAllEmployees());
    }

    // GET /api/employees/1
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        return service.getEmployeeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/employees
    @PostMapping
    public ResponseEntity<Employee> createEmployee(
            @Valid @RequestBody Employee employee) {
        Employee saved = service.createEmployee(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /api/employees/1
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody Employee employee) {
        try {
            return ResponseEntity.ok(service.updateEmployee(id, employee));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /api/employees/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        try {
            service.deleteEmployee(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET /api/employees/department/Engineering
    @GetMapping("/department/{dept}")
    public ResponseEntity<List<Employee>> getByDepartment(
            @PathVariable String dept) {
        return ResponseEntity.ok(service.getByDepartment(dept));
    }

    // GET /api/employees/highest-paid
    @GetMapping("/highest-paid")
    public ResponseEntity<Employee> getHighestPaid() {
        return service.getHighestPaid()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/employees/salary-bill
    @GetMapping("/salary-bill")
    public ResponseEntity<Double> getTotalSalaryBill() {
        return ResponseEntity.ok(service.getTotalSalaryBill());
    }

    //GET /api/employees/experience/5
    @GetMapping("/experience/{years}")
    public ResponseEntity<List<Employee>>getExperiencedEmployees(@PathVariable int years){
        return ResponseEntity.ok(service.getExperiencedEmployees(years));
    }

    //GET /api/employees/avgbydept
    @GetMapping("/avgbydept")
    public ResponseEntity<Map<String, Double>>getAverageSalaryByDepartment(){
        return ResponseEntity.ok(service.getAverageSalaryByDepartment());
    }
//Testing error page
//    //GET /api/employees/error
//    @GetMapping("/error")
//    public String testError() {
//
//        throw new RuntimeException("Testing global exception handler");
//    }
}