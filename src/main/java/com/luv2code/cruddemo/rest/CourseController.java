package com.luv2code.cruddemo.rest;

import com.luv2code.cruddemo.dao.AppDAO;
import com.luv2code.cruddemo.entity.Course;
import com.luv2code.cruddemo.entity.Student;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {


    private final AppDAO appDAO;

    @Autowired
    public CourseController(AppDAO appDAO) {
        this.appDAO = appDAO;
    }

    @GetMapping("/instructor/{instructorId}")
    public List<Course> getCoursesByInstructorId(@PathVariable int instructorId) {
        return appDAO.findCoursesByInstructorId(instructorId);
    }

    @PutMapping("/{id}")
    public Course updateCourse(@PathVariable int id, @RequestBody Course course) {

        course.setId(id);       // obavezno postavi ID iz URL-a
        appDAO.update(course);  // tvoja merge metoda
        return course;
    }
    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable int id) {
        Course course = appDAO.findCourseById(id);

        if (course == null) {
            throw new RuntimeException("Course id not found: " + id);
        }

        return course;
    }
    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable int id) {

        appDAO.deleteCourseById(id);

        return "Deleted course with id: " + id;
    }
    @Transactional
    @PostMapping
    public Course createCourse(@RequestBody Course course) {
        List<Student> students = course.getStudents() != null
                ? new ArrayList<>(course.getStudents())
                : new ArrayList<>();

        course.setStudents(new ArrayList<>()); // isprazni originalnu listu da se izbegne ConcurrentModification

        for (Student s : students) {
            course.addStudent(s);  // koristi addStudent koji već ažurira obostrane veze
        }

        appDAO.save(course);
        return course;
    }

}
