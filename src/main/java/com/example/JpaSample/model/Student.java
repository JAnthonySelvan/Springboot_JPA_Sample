package com.example.JpaSample.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
@Entity
public class Student {
    @Id
    private int id;
    private String name;
    private int age;
    private String tecnology;

    public Student(int id, String name, int age, String tecnology) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.tecnology = tecnology;
    }

    public Student() {

}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getTecnology() {
        return tecnology;
    }

    public void setTecnology(String tecnology) {
        this.tecnology = tecnology;
    }

//    public Student() {
//    }
}
