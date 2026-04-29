package com.data2410.studentmanegmentapi;

import java.util.List;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/Students")
public class StudentController {


    private final StudentRepository studentRepository;

    public StudentController (StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @PostMapping("/calculate-grades")
    public List<Student> calculateGrades () {

        List<Student> students = studentRepository.findAll();

        for (Student student : students) {
            student.setGrade(getGrade(student.getMarks()));
        }

        studentRepository.saveAll(students);

        return students;
    }

    private String getGrade(int marks) {

        if (marks >= 90) return "A";
        if (marks >= 80) return "B";
        if (marks >= 70) return "C";
        return "D";

    }



}
