package com.example.learningmanagementsystem.Controller;

import Api.ApiResponse;
import com.example.learningmanagementsystem.Model.Course;
import com.example.learningmanagementsystem.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;


    @GetMapping("/get")
    public ResponseEntity<?> getCourses() {
        return ResponseEntity.status(HttpStatus.OK).body(courseService.getCourses());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@RequestBody @Valid Course course, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        courseService.addCourse(course);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Course added successfully."));
    }

    @PutMapping("/update/{courseCode}")
    public ResponseEntity<?> updateCourse(@PathVariable String courseCode, @RequestBody @Valid Course course, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }

        boolean updated = courseService.updateCourse(courseCode, course);
        if (updated) {
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Course updated successfully"));
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Course not found"));
    }

    @DeleteMapping("/delete/{courseCode}")
    public ResponseEntity<?> deleteCourse(@PathVariable String courseCode) {
        boolean deleted = courseService.deleteCourse(courseCode);
        if (deleted) {
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Course deleted successfully"));
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Course not found"));
    }


    @GetMapping("/get-category/{category}")
    public ResponseEntity<?> getCoursesByCategory(@PathVariable String category) {
        if (!category.matches("^(math|science|language|tech)$")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Category must be math, science, language or tech"));
        }
        ArrayList<Course> categoryCourses = courseService.getCoursesByCategory(category);

        if (categoryCourses.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse("No courses found in this category"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(categoryCourses);
    }

    @PutMapping("/toggle-status/{courseCode}")
    public ResponseEntity<?> toggleStatus(@PathVariable String courseCode) {
        boolean toggled = courseService.toggleStatus(courseCode);

        if (toggled) {
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Course status toggled successfully"));
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Course not found"));
    }

    @PutMapping("/change-weight/{courseCode}/{newWeight}")
    public ResponseEntity<?> changeWeight(@PathVariable String courseCode, @PathVariable int newWeight) {
        if (newWeight <= 0 || newWeight >= 10)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("weight must be positive, max is 10"));
        boolean changed = courseService.changeWeight(courseCode, newWeight);
        if (changed) {
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Course weight changed successfully"));
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Course not found"));
    }

    @GetMapping("/get-heavier/{minWeight}")
    public ResponseEntity<?> getHeavyCourses(@PathVariable int minWeight) {

        if (minWeight <= 0 || minWeight >= 10)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("weight must be positive, max is 10"));

        ArrayList<Course> heavierCourses = courseService.getHeavierCourses(minWeight);
        if (heavierCourses.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse("No courses found with weight greater than " + minWeight));
        }
        return ResponseEntity.status(HttpStatus.OK).body(heavierCourses);
    }
}
