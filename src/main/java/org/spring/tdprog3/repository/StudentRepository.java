package org.spring.tdprog3.repository;

import org.spring.student.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {

    private final List<Student> students = new ArrayList<>();

    public List<Student> saveAll(List<Student> newStudents) {
        students.addAll(newStudents);
        return newStudents;
    }

    public List<Student> findAll() {
        return students;
    }
}
