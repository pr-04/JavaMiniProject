package com.example.studentmgmt.main;

import com.example.studentmgmt.config.AppConfig;
import com.example.studentmgmt.model.Student;
import com.example.studentmgmt.service.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);
        StudentService service = context.getBean(StudentService.class);
        Student s1 = new Student("Priyanshu", "CSE");
        service.addStudent(s1);
        List<Student> list = service.listStudents();
        for (Student s : list) System.out.println(s);
        context.close();
    }
}