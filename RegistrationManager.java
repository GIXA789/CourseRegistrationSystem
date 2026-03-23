/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package courseregistrationsystem;

import java.util.ArrayList;
import java.util.List;

public class RegistrationManager {
    private static RegistrationManager instance;
    private List<Course> registeredCourses;

    private RegistrationManager() {
        registeredCourses = new ArrayList<>();
    }

    public static RegistrationManager getInstance() {
        if (instance == null) {
            instance = new RegistrationManager();
        }
        return instance;
    }

    public void addCourse(Course course) {
        registeredCourses.add(course);
        course.registerStudent();
    }

    public void displayRegistrations() {
        System.out.println("\nRegistered Courses:");
        for (Course course : registeredCourses) {
            System.out.println("- " + course.getCourseName());
        }
    }
}
