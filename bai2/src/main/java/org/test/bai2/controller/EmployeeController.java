package org.test.bai2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.test.bai2.modal.Employees;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    @GetMapping
    public List<Employees> getEmployees() {

        return List.of(
                new Employees(1L, "Nguyen Van A", "IT"),
                new Employees(2L, "Tran Thi B", "HR"),
                new Employees(3L, "Le Van C", "Marketing")
        );
    }
}
