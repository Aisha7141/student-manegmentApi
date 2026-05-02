package com.data2410.studentmanegmentapi;

import java.util.List;
import org.springframework.web.bind.annotation.*;

/* Implementation of task 1
We use conrtoller for handeling student related API requests
Calculate all students grades based on their marks
Update database accordingly
*/
@RestController // mark this class as REST controller
@RequestMapping("/api/Students") // Base path for students REST API
public class StudentController {

    // Repository to access studnet information that is stored in the database
    private final StudentRepository studentRepository;

    // Constructor to connect repository to the controller
    public StudentController (StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    // Calculate grades endpoint
    @PostMapping("/calculate-grades")
    public List<Student> calculateGrades () {

        // To get all students from the database
        List<Student> students = studentRepository.findAll();
         //go through each student and calculate their grades
        for (Student student : students) {
            student.setGrade(getGrade(student.getMarks()));
        }
         //  update grades
        studentRepository.saveAll(students);
        // return the results
        return students;
    }
     // help method that is used to determine student's grad ebased on their mark
    private String getGrade(int marks) {

        if (marks >= 90) return "A"; // if the student has a mark that is 80 or higher, assign grade A
        if (marks >= 80) return "B";
        if (marks >= 70) return "C";
        return "D"; // other remaining values falls into the grade D category

    }



}
