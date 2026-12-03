package com.module2.module2MVC.dto;

import com.module2.module2MVC.annotations.EmployeeRoleValidation;
import jakarta.validation.constraints.*;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@NoArgsConstructor
public class EmployeeDTO {
    private Long id;
    @NotBlank(message = "Name of employee cannot be blank")
    @Size(min = 3, max = 20, message = "Number of charecters in name must be in range: [3, 10]")
    private String name;

    @Email(message = "Email must be a valid email")
    private String email;

    @Max(value = 80, message = "Age of employee must be less than 80")
    @Min(value = 18, message = "Age of employee must be greater than 18")
    private Integer age;

    @NotBlank(message = "Role of employee cannot be blank")
//    @Pattern(regexp = "^(ADMIN|USER)$", message = "Role of Employee must be ADMIN or USER")
    @EmployeeRoleValidation //Custom Validation
    private String role; //ADMIN, USER

    @NotNull(message = "Salary of employee cannot be Null")
    @Positive(message = "Salary of employee must be +ve")
    @Digits(integer = 6, fraction = 2, message = "The salary must be in the form XXXXXX.XX")
    @DecimalMax(value = "100000.99")
    @DecimalMin(value = "100.50")
    private Double salary;

    @PastOrPresent(message = "DateOfJoining of an employee must be Past or Present")
    private LocalDate dateOfJoining;

    @AssertTrue(message = "The employee must be active")
    private Boolean active;

    public EmployeeDTO(Long id, String name, String email, Integer age, String role, Double salary, LocalDate dateOfJoining, Boolean active) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.role = role;
        this.salary = salary;
        this.dateOfJoining = dateOfJoining;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Integer getAge() {
        return age;
    }

    public String getRole() {
        return role;
    }

    public Double getSalary() {
        return salary;
    }

    public LocalDate getDateOfJoining() {
        return dateOfJoining;
    }

    public Boolean getActive() {
        return active;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public void setDateOfJoining(LocalDate dateOfJoining) {
        this.dateOfJoining = dateOfJoining;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}
