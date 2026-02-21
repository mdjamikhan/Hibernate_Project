package com.lpu.serviceLayer;

import com.lpu.dao.Coursedao;
import com.lpu.entity.Course;

public class CourseService {

    private Coursedao cours = new Coursedao();

     public Course addCourse(String name, String trainerName) {
        if (name == null || name.isEmpty() || trainerName == null || trainerName.isEmpty()) {
            throw new IllegalArgumentException("Please put correct details");
        }

        Course c = new Course(name, trainerName);
        return cours.saveCourse(c);    
    }

     public Course findById(int id) {
        Course cor = cours.findCourseById(id);
        if (cor == null) {
            throw new IllegalArgumentException("Course ID is not valid");
        }
        return cor;
    }
     public void assignCourseToStudent(int studentId, int courseId) {
          cours.giveCourseToStudent(studentId, courseId);
     }

     public void updateCourse(int id, String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty");
        }

        Course cor = cours.findCourseById(id);
        if (cor == null) {
            throw new IllegalArgumentException("Course ID is not valid");
        }

        cours.updateCourse(id, name);   
    }
}
