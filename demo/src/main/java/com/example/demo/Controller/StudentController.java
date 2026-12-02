package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Students;
import com.example.demo.Service.StudentService;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
@RequestMapping ("/api")
public class StudentController{
    
    public final StudentService service;

    public StudentController(StudentService service){
        this.service=service;
    }
    
    @PostMapping("/student")
    public Students addStudent(@RequestBody Students student) {
        return service.addStudent(student);
    }

    @GetMapping("/student")
    public List<Students> getAllStud(){
        return service.getAllStud();
    }
    
    @GetMapping("/student/{id}")
    public Students getstudById(@PathVariable int id) {
        return service.getStudById(id);
    }
    
    @DeleteMapping ("/student/{id}")
    public String deletestud(@PathVariable int id){
        try{
            service.delstudbyid(id);
            return "Deleted Successfully !";
        }
        catch(Exception e){
            return "Error !";
        }
    }

    @PutMapping("/student/{id}")
    public Students updStud(@PathVariable int id, @RequestBody Students student){
        return service.updateStud(id, student);
    }

    @GetMapping("/student/department/{department}")
    public Students getStudentByDept(@PathVariable String department) {
        return service.getStudByDept(department);
    }

    @GetMapping("/student/feeStatus/{status}")
    public Students getStudentByFee(@PathVariable String status) {
        return service.getStudByFee(status);
    }
    
}
