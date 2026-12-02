package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.StudentDAO;
import com.example.demo.Model.Students;

@Service 
public class StudentService {
    private final StudentDAO dao;

    public StudentService(StudentDAO dao){
        this.dao = dao;
    }

    public Students addStudent(Students student){
        return dao.saveStudent(student);
    }

    public List<Students>getAllStud(){
        return dao.getAllStudents();
    }

    public Students getStudById(int id){
        return dao.getStudentById(id);
    }

    public void delstudbyid(int id){
        dao.deleteStudent(id);
    }

    public Students updateStud(int id, Students student){
        return dao.updateStudent(id, student);
    }

    public Students getStudByDept(String department){
        return dao.getStudentByDept(department);
    }

    public Students getStudByFee(String fee_status){
        return dao.getStudentByFee(fee_status);
    }
    
}
