package com.example.studentmgmt.service;

import com.example.studentmgmt.model.Student;
import java.util.List;

public interface StudentService {
    void addStudent(Student student);
    List<Student> listStudents();
}