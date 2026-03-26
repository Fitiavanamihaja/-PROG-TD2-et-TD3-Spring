package org.spring.tdprog3.validator;

import org.spring.tdprog3.entity.StudentEntity;
import org.spring.tdprog3.exception.BadRequestException;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StudentValidator {

    public void validate(List<StudentEntity> students) {
        for (StudentEntity s : students) {
            if (s.getFirstName() == null ||
                    s.getLastName() == null ||
                    s.getReference() == null) {
                throw new BadRequestException("Tous les champs sont obligatoires");
            }
        }
    }
}