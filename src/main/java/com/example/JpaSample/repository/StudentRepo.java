package com.example.JpaSample.repository;

import com.example.JpaSample.model.Student;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {
    List<Student> findByName(String name);
    @Query(nativeQuery = true ,value = "SELECT * FROM student WHERE age =:age AND tecnology =:technology")
    List<Student> findByAgeAndTech(@Param("age") int age, @Param("technology") String technology);
}
