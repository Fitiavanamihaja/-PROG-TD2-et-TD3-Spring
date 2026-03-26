package org.spring.tdprog3.service;

import org.spring.tdprog3.entity.StudentEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final List<StudentEntity> students = new ArrayList<>();

    public List<StudentEntity> addStudents(List<StudentEntity> newStudents) {
        students.addAll(newStudents);
        return students;
    }

    public List<StudentEntity> getAllStudents() {
        return students;
    }

    public List<String> getStudents() {
        return students.stream()
                .map(StudentEntity::getFirstName)
                .collect(Collectors.toList());
    }
}