package com.example.studentmgmt.dao;

import com.example.studentmgmt.model.Student;
import java.util.List;

public interface StudentDAO {
    void saveStudent(Student student);
    List<Student> getAllStudents();
}