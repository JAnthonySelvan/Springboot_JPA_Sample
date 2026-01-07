package com.example.JpaSample.controler;

import com.example.JpaSample.model.Student;
import com.example.JpaSample.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
public class StudentControler {
    @Autowired
    StudentService studentService;
    @GetMapping("students")
    public List<Student> getstudents(){
        return studentService.getstudents();
    }
    @PostMapping("students")
    public String addstudent(@RequestBody Student student){
        studentService.addstudent(student);
        return "Added...";
    }
    @GetMapping("students/{id}")
    public Student getstudent(@PathVariable int id){
       return studentService.getStudent(id);
    }
    @PutMapping("students")
    public String updatestudent(@RequestBody Student student){
        studentService.updateStudent(student);
        return "Updated Successfully";
    }
    @DeleteMapping("students/{id}")
    public String deletestudent(@PathVariable int id){
        studentService.deleteStudent(id);
        return "Deleted Successfully...";
    }
    @DeleteMapping("students/clear")
    public String clearstudent(){
        studentService.clearStudent();
        return "Cleared all successfully...";
    }
    @GetMapping("student/{name}")
    public List<Student> getbyname(@PathVariable("name") String name){
        return studentService.getByName(name);
    }
    @PostMapping("student")
    public List<Student> getbyageandtechnology(@Param("age") int age,@Param("technology") String technology){
        return studentService.getbyageandtechnology(age,technology);
    }
}
