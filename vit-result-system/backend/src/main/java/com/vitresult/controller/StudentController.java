package com.vitresult.controller;

import com.vitresult.entity.Student;
import com.vitresult.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins="*")
@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping
    public Student saveStudent(
            @RequestBody Student student){

        return service.saveStudent(student);
    }
}