package com.module2.module2MVC.controllers;

import com.module2.module2MVC.dto.EmployeeDTO;
import com.module2.module2MVC.entities.EmployeeEntity;
import com.module2.module2MVC.repositories.EmployeeRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    //DI (@Repository comes from @Component, so it is also a bean)
    private final EmployeeRepository employeeRepository;
    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    //But we must ! directly access the entity inside controller (Service Layer is for that)
    @GetMapping("/{employeeId}")
    public EmployeeEntity getEmployeeById(@PathVariable(name = "employeeId") Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    @GetMapping
    public List<EmployeeEntity> optionalParameters(@RequestParam(required = false, name = "inputAge") Integer age,
                                                   @RequestParam(required = false) String sortBy) {
        return employeeRepository.findAll();
    }
}
