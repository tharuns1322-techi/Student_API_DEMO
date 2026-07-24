package com.Employee.demo.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.Employee.demo.entity.Teacher;

@Repository
public interface TeacherRespositoty extends JpaRepository<Teacher, Long> {

}