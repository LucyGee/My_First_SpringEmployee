package com.lucy.employee.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity                          // tells JPA this is a database table
@Table(name = "employees")       // the actual table name
@Data                            // Lombok: generates getters, setters, toString
@NoArgsConstructor               // Lombok: generates no-args constructor
@AllArgsConstructor              // Lombok: generates all-args constructor
public class Employee {

    @Id                          // this is the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto-increment
    private Long id;

    @Column(nullable = false)    // NOT NULL in SQL
    @NotBlank(message="Name is required")
    private String name;

    @Column(unique = true)       // UNIQUE constraint
    @Email(message="Invalid Email Format")
    private String email;

    @Column(nullable = false)
    private String department;

    @Column(nullable = false)
    @Positive(message= "Salary Must be Positive")
    private Double salary;

    @Column(name = "years_of_experience")
    private Integer yearsOfExperience;
}