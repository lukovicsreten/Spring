package com.luv2code.cruddemo.rest;
import com.luv2code.cruddemo.dao.AppDAO;
import com.luv2code.cruddemo.entity.Instructor;
import com.luv2code.cruddemo.entity.InstructorDetail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.List;
@RestController
@RequestMapping("/api/instructors")
public class InstructorRest {

    private final AppDAO appDAO;

    @Autowired
    public InstructorRest(AppDAO appDAO) {
        this.appDAO = appDAO;
    }

    // CREATE instructor
    @PostMapping
    public String createInstructor(@RequestBody Instructor instructor) {
        appDAO.save(instructor);
        return "Instructor saved: " + instructor.getFirstName() + " " + instructor.getLastName();
    }

    @GetMapping
    public List<Instructor> getAllInstructors() {
        return appDAO.findAllInstructors();
    }
    // READ instructor by id
    @GetMapping("/{id}")
    public Instructor getInstructor(@PathVariable int id) {
        Instructor instructor = appDAO.findInstructorById(id);

        if (instructor == null) {
            throw new RuntimeException("Instructor id not found: " + id);
        }

        return instructor;
    }

    // DELETE instructor by id
    @DeleteMapping("/{id}")
    public String deleteInstructor(@PathVariable int id) {
        appDAO.deleteInstructorById(id);
        return "Deleted instructor with id: " + id;
    }

    @GetMapping("/join/{id}")
    public Instructor getInstructorjoin(@PathVariable int id) {
        Instructor instructor = appDAO.findInstructorByIdJoinFetch(id);

        if (instructor == null) {
            throw new RuntimeException("Instructor id not found: " + id);
        }

        return instructor;
    }

    @PutMapping("/{id}")
    public Instructor updateInstructor(@PathVariable int id, @RequestBody Instructor instructor) {

        Instructor existing = appDAO.findInstructorById(id);

        if (existing == null) {
            throw new RuntimeException("Instructor id not found: " + id);
        }

        // osiguraj da ID bude isti kao u URL-u
        instructor.setId(id);

        appDAO.update(instructor);

        return instructor;
    }


}
