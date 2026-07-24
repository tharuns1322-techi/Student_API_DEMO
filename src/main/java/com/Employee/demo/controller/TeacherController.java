package com.Employee.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TeacherController {

    @GetMapping("/teachers")
    public String getTeachers() {
        return "List of teachers";
    }

}
