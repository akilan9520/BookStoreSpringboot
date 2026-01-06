package com.example.Course.Registration.System.controller;




import com.example.Course.Registration.System.model.Course;
import com.example.Course.Registration.System.repository.CourseRepo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CreateCourse {

    private final CourseRepo courseRepo;

    public CreateCourse(CourseRepo courseRepo) {
        this.courseRepo = courseRepo;
    }

    @PostMapping("/post")
    public ResponseEntity<Course> addCourse(@RequestBody Course course) {
        Course savedCourse = courseRepo.save(course);
        return new ResponseEntity<>(savedCourse, HttpStatus.CREATED);
    }
}
