package com.example.studentmgmt.service;

import com.example.studentmgmt.dao.StudentDAO;
import com.example.studentmgmt.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentDAO studentDAO;
    @Override
    @Transactional
    public void addStudent(Student student) { studentDAO.saveStudent(student); }
    @Override
    @Transactional(readOnly = true)
    public List<Student> listStudents() { return studentDAO.getAllStudents(); }
}