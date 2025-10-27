package com.example.crud2.Controller;

import com.example.crud2.Model.Student;
import com.example.crud2.Service.StuServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    StuServiceImpl service;

    @PostMapping("/add")
     public String addStu(@RequestBody Student s){
        return service.addStudent(s);
    }

    @GetMapping("/getall")
     public List<Student> getAllaStu(){
        return  service.getAllStudent();
    }

    @PutMapping("/update/{id}")
    public String updateStudent(@PathVariable int id,@RequestBody Student s){
        return service.updateStudent(id,s);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id,@RequestBody Student s) {
        return service.deleteStudent(id,s);
    }
    @GetMapping("/selectbyid/{id}")
    public Student getOneStudent(@PathVariable int id){
        return service.getOneStudent(id);
    }
}