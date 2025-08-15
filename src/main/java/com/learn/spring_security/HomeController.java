package com.learn.spring_security;

import com.learn.spring_security.model.Student;
import com.learn.spring_security.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
public class HomeController {

    @Autowired
    private StudentService service;

    @GetMapping("/")
    public String homeCall(HttpServletRequest request){
        return "It's Home Calling: " + request.getSession().getId();
    }

    @GetMapping("/allStudents")
    public List<Student> getStudents(){
        return service.getAllStudents();
    }

    @GetMapping("/student/{id}")
    public Student getStudentById(@PathVariable int id){
        return service.getStudentById(id);
    }

    @GetMapping("/students")
    public List<Student> getStudentsByUsername(@RequestParam String username) {
        return service.getStudentsByUsername(username);
    }

    @PostMapping("/add-student")
    public Student addStudent(@RequestBody Student student){
        return service.addStudent(student);
    }
}
