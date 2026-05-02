package com.data2410.studentmanegmentapi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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

    //Task 2

    @GetMapping("/report")
    public List<Map<String, Object>> report(){

        List<Student> students = studentRepository.findAll();

        //Store students by course
        Map <String, List<Student>> studentsGroupedByC = new HashMap<>();

        // groupe students by course
        for (Student student : students) {
            String Gcourse = student.getCourse();

            if (!studentsGroupedByC.containsKey(Gcourse)) {
                studentsGroupedByC.put(Gcourse, new ArrayList<Student>());
            }

            studentsGroupedByC.get(Gcourse).add(student);
        }

        //Store the Report list
        List<Map<String, Object>> reportList = new ArrayList<>();
        for (String courseName : studentsGroupedByC.keySet()){

            List<Student> courseStudents = studentsGroupedByC.get(courseName);

            //Initialize counters
            int totalStudents = courseStudents.size();
            int totalMarks = 0;
            int countA = 0;
            int countB = 0;
            int countC = 0;
            int countD = 0;


            for (Student student : courseStudents) {
                totalMarks += student.getMarks();

                //Count no. of each grade
                if("A".equals(student.getGrade()))
                    countA++;
                else if("B".equals(student.getGrade()))
                    countB++;
                else if ("C".equals(student.getGrade()))
                    countC++;
                else if ("D".equals(student.getGrade()))
                    countD++;
            }

            // calculating average marks for the course
            double marksAverage = (double) totalMarks / totalStudents;

            Map<String, Integer> gradeDistribution  = new HashMap<>();
            gradeDistribution.put("A", countA);
            gradeDistribution.put("B", countB);
            gradeDistribution.put("C", countC);
            gradeDistribution.put("D", countD);

            //creating course report
            Map<String, Object> courseRep = new HashMap<>();
            courseRep.put("courseName",courseName);
            courseRep.put("totalStudents",totalStudents);
            courseRep.put("averageMarks",marksAverage);
            courseRep.put("gradeDistribution",gradeDistribution);

            //Adding this
            reportList.add(courseRep);

        }
        return reportList;

    }

}
