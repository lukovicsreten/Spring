package com.luv2code.cruddemo.rest;

import com.luv2code.cruddemo.dao.AppDAO;
import com.luv2code.cruddemo.entity.InstructorDetail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/instructorDetails")
public class InstructorDetailController {

    private final AppDAO appDAO;

    @Autowired
    public InstructorDetailController(AppDAO appDAO) {
        this.appDAO = appDAO;
    }

    // GET - vrati jedan InstructorDetail po ID
    @GetMapping("/{id}")
    public InstructorDetail getInstructorDetail(@PathVariable int id) {
        InstructorDetail detail = appDAO.findInstructorDetailById(id);

        if (detail == null) {
            throw new RuntimeException("InstructorDetail not found - id: " + id);
        }

        return detail;
    }

    // DELETE - obriši InstructorDetail po ID
    @DeleteMapping("/{id}")
    public String deleteInstructorDetail(@PathVariable int id) {
        appDAO.deleteInstructorDetailById(id);
        return "Deleted InstructorDetail id: " + id;
    }
}