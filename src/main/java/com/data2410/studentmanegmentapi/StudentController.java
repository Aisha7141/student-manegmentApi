package com.data2410.studentmanegmentapi;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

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
    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get one student by id, or 404 if the student does not exist
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return studentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update an existing student's name, course and marks
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateStudent(@PathVariable Long id, @RequestBody Student updated) {
        return studentRepository.findById(id)
                .map(student -> {
                    student.setName(updated.getName());
                    student.setCourse(updated.getCourse());
                    student.setMarks(updated.getMarks());
                    studentRepository.save(student);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete a student by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (!studentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        studentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Endpoint to create a new student, this is used for testing
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    // Calculate grades endpoint
    @PostMapping("/calculate-grades")
    public List<Student> calculateGrades() {

        // To get all students from the database
        List<Student> students = studentRepository.findAll();
        // go through each student and calculate their grades
        for (Student student : students) {
            student.setGrade(getGrade(student.getMarks()));
        }
        // update grades
        studentRepository.saveAll(students);
        // return the results
        return students;
    }

    // help method that is used to determine student's grad ebased on their mark
    private String getGrade(int marks) {

        if (marks >= 90)
            return "A"; // if the student has a mark that is 90 or higher, assign grade A
        if (marks >= 80)
            return "B";
        if (marks >= 70)
            return "C";
        return "D"; // other remaining values falls into the grade D category

    }
    // Task 2

    @GetMapping("/report")
    public List<Map<String, Object>> report() {

        List<Student> students = studentRepository.findAll();

        // Store students by course
        Map<String, List<Student>> studentsGroupedByC = new HashMap<>();

        // groupe students by course
        for (Student student : students) {
            String Gcourse = student.getCourse();

            if (!studentsGroupedByC.containsKey(Gcourse)) {
                studentsGroupedByC.put(Gcourse, new ArrayList<Student>());
            }

            studentsGroupedByC.get(Gcourse).add(student);
        }

        // Store the Report list
        List<Map<String, Object>> reportList = new ArrayList<>();
        for (String courseName : studentsGroupedByC.keySet()) {

            List<Student> courseStudents = studentsGroupedByC.get(courseName);

            // Initialize counters
            int totalStudents = courseStudents.size();
            int totalMarks = 0;
            int countA = 0;
            int countB = 0;
            int countC = 0;
            int countD = 0;

            for (Student student : courseStudents) {
                totalMarks += student.getMarks();

                // Count no. of each grade
                if ("A".equals(student.getGrade()))
                    countA++;
                else if ("B".equals(student.getGrade()))
                    countB++;
                else if ("C".equals(student.getGrade()))
                    countC++;
                else if ("D".equals(student.getGrade()))
                    countD++;
            }

            // calculating average marks for the course
            double marksAverage = (double) totalMarks / totalStudents;

            Map<String, Integer> gradeDistribution = new HashMap<>();
            gradeDistribution.put("A", countA);
            gradeDistribution.put("B", countB);
            gradeDistribution.put("C", countC);
            gradeDistribution.put("D", countD);

            // creating course report
            Map<String, Object> courseRep = new HashMap<>();
            courseRep.put("courseName", courseName);
            courseRep.put("totalStudents", totalStudents);
            courseRep.put("averageMarks", marksAverage);
            courseRep.put("gradeDistribution", gradeDistribution);

            // Adding this
            reportList.add(courseRep);

        }
        return reportList;

    }

}
