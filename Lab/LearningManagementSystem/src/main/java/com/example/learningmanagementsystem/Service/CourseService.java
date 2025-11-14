package com.example.learningmanagementsystem.Service;

import com.example.learningmanagementsystem.Model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CourseService {

    ArrayList<Course> courses = new ArrayList<>();

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public boolean updateCourse(String courseCode, Course course) {
        for (int i = 0; i < courses.size(); i++) {
            Course c = courses.get(i);
            if (c.getCourseCode().equals(courseCode)) {
                courses.set(i, course);
                return true;
            }
        }
        return false;
    }

    public boolean deleteCourse(String courseCode) {
        for (int i = 0; i < courses.size(); i++) {
            Course c = courses.get(i);
            if (c.getCourseCode().equals(courseCode)) {
                courses.remove(i);
                return true;
            }
        }
        return false;
    }



    public ArrayList<Course> getCoursesByCategory(String category) {
        ArrayList<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getCategory().equals(category)) {
                result.add(c);
            }
        }
        return result;
    }


    public boolean toggleStatus(String courseCode) {
        for (Course c : courses) {
            if (c.getCourseCode().equals(courseCode)) {

                if (c.getStatus().equals("active")) {
                    c.setStatus("inactive");
                } else {
                    c.setStatus("active");
                }

                return true;
            }
        }
        return false;
    }

    public boolean changeWeight(String courseCode, int newWeight) {
        for (Course c : courses) {
            if (c.getCourseCode().equals(courseCode)) {
                c.setWeight(newWeight);
                return true;
            }
        }
        return false;
    }


    public ArrayList<Course> getHeavierCourses(int minWeight) {
        ArrayList<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getWeight() >= minWeight) {
                result.add(c);
            }
        }
        return result;
    }
}
