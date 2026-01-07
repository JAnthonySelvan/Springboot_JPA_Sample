package com.example.JpaSample.service;

import com.example.JpaSample.model.Student;
import com.example.JpaSample.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    StudentRepo studentrepo;

    public List<Student> getstudents() {
        return studentrepo.findAll();
    }

    public void addstudent(Student student) {
        studentrepo.save(student);
    }

    public Student getStudent(int id) {
        return studentrepo.findById(id).orElse(new Student());
    }

    public void updateStudent(Student student) {
        studentrepo.save(student);
    }

    public void deleteStudent(int id) {
        studentrepo.deleteById(id);
    }

    public void clearStudent() {
        studentrepo.deleteAll();
    }

    public List<Student> getByName(String name) {
        return studentrepo.findByName(name);
    }

    public List<Student> getbyageandtechnology(int age, String technology) {
        return studentrepo.findByAgeAndTech(age, technology);
    }
}
