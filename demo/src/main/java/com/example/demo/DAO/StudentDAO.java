package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Model.Students;
import com.example.demo.Repository.StudentRepository;

@Component
public class StudentDAO {
    
    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository){
        this.repository=repository;
    }

    public Students saveStudent(Students student){
        return repository.save(student);
    }

    public List<Students>getAllStudents(){
        return repository.findAll();
    }

    public Students getStudentById(int id){
        return repository.findById(id).get();
    }

    public void deleteStudent(int id){
        repository.deleteById(id);
    }

    public Students updateStudent(int id, Students student){
        Students oldData=repository.findById(id).orElseThrow();
        oldData.setStudent_name(student.getStudent_name());
        oldData.setEmail(student.getEmail());
        oldData.setPhone_number(student.getPhone_number());
        oldData.setDepartment(student.getDepartment());
        oldData.setYear(student.getYear());
        oldData.setAdmission_date(student.getAdmission_date());
        oldData.setFeeStatus(student.getFeeStatus());

        return repository.save(oldData);
    }

    public Students getStudentByDept(String department) {
        return repository.findByDepartment(department).orElse(null);
    }

    public Students getStudentByFee(String feeStatus){
        return repository.findByFeeStatus(feeStatus).get();
    }

}

