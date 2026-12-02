package com.example.demo.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Model.Students;
 
public interface StudentRepository extends JpaRepository<Students,Integer> {

    Optional<Students> findByDepartment(String department);

    Optional<Students> findByFeeStatus(String feeStatus);
}