package com.example;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    List<String> employees = new ArrayList<>();

    @GetMapping
    public List<String> getEmployees() {
        return employees;
    }

    @PostMapping
    public String addEmployee(@RequestBody String name) {
        employees.add(name);
        return "Employee added: " + name;
    }
}
