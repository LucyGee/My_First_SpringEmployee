package com.lucy.employee.repository;

import com.lucy.employee.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Map;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Spring generates SQL from the method name automatically!
    List<Employee> findByDepartment(String department);

    List<Employee> findBySalaryGreaterThan(Double salary);

    List<Employee> findByYearsOfExperienceGreaterThanEqual(Integer years);

    // custom query when method name gets too long
    @Query("SELECT e FROM Employee e WHERE e.salary > :minSalary " +
            "AND e.department = :dept")
    List<Employee> findHighEarnersInDept(
            @Param("minSalary") Double minSalary,
            @Param("dept") String dept
    );
}