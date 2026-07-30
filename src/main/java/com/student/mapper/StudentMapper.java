package com.student.mapper;

import com.student.dto.StudentDTO;
import com.student.entity.Student;

public class StudentMapper {

    public static StudentDTO mapToDTO(Student student) {

        StudentDTO dto = new StudentDTO();

        dto.setId(student.getId());
        dto.setFirstName(student.getFirstName());
        dto.setLastName(student.getLastName());
        dto.setEmail(student.getEmail());
        dto.setMobile(student.getMobile());
        dto.setCourse(student.getCourse());
        dto.setGender(student.getGender());

        return dto;
    }

    public static Student mapToEntity(StudentDTO dto) {

        Student student = new Student();

        student.setId(dto.getId());
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());
        student.setMobile(dto.getMobile());
        student.setCourse(dto.getCourse());
        student.setGender(dto.getGender());

        return student;
    }

}