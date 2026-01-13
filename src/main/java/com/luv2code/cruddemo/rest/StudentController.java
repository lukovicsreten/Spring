package com.luv2code.cruddemo.rest;

import com.luv2code.cruddemo.dao.AppDAO;
import com.luv2code.cruddemo.entity.Course;
import com.luv2code.cruddemo.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {

    private AppDAO appDAO;

    @Autowired
    public StudentController(AppDAO appDAO) {
        this.appDAO = appDAO;
    }
    @GetMapping("/students/{studentId}/courses")
    public Student getStudentWithCourses(@PathVariable int studentId) {

        Student tempStudent = appDAO.findStudentAndCoursesByStudentId(studentId);

        if (tempStudent == null) {
            throw new RuntimeException("Student id not found - " + studentId);
        }

        return tempStudent;
    }
    @PostMapping("/students/{studentId}/courses")
    public Student addCoursesToStudent(
            @PathVariable int studentId,
            @RequestBody List<Course> newCourses) {

        Student student = appDAO.findStudentAndCoursesByStudentId(studentId);

        for (Course c : newCourses) {
            student.addCourse(new Course(c.getTitle()));
        }

        appDAO.update(student);

        return student;
    }
    @DeleteMapping("/students/{id}")
    public String deleteStudent(@PathVariable int id) {
        appDAO.deleteStudentById(id);
        return "Deleted STUDENT with id: " + id;
    }
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        appDAO.save(student);
        return student;
    }

}
