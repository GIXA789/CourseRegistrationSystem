/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package courseregistrationsystem;

public class PhysicalCourse implements Course {
    private String courseName;

    public PhysicalCourse(String courseName) {
        this.courseName = courseName;
    }

    @Override
    public String getCourseName() {
        return courseName;
    }

    @Override
    public void registerStudent() {
        System.out.println("Student registered for physical course: " + courseName);
    }
}
