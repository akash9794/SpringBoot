package com.module2.module2MVC.controllers;

import com.module2.module2MVC.dto.EmployeeDTO;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @GetMapping("/{employeeId}")
    public EmployeeDTO getEmployeeById(@PathVariable(name = "employeeId") Long id) {
        return new EmployeeDTO(id, "Akash", "akash@gmail.com", 22, LocalDate.of(2026, 11, 12), true);
    }

    @GetMapping
    public String optionalParameters(@RequestParam(required = false, name = "inputAge") Integer age,
                                     @RequestParam(required = false) String sortBy) {
        return "This is the response age: " + age + " sorted by " + sortBy;
    }
}
