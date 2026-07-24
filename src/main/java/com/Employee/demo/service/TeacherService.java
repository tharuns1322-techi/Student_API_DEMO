package com.Employee.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Employee.demo.repository.TeacherRespositoty;
import java.util.List;
import com.Employee.demo.entity.Teacher;

@Service
public class TeacherService {

    @Autowired
    private TeacherRespositoty teacherRepository;

    public List<Teacher> getTeachers() {
        return teacherRepository.findAll();
    }

    public Teacher addTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

}
