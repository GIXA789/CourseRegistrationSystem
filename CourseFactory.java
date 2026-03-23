/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package courseregistrationsystem;

public class CourseFactory {

    public static Course createCourse(String type, String courseName) {
        if (type.equalsIgnoreCase("online")) {
            return new OnlineCourse(courseName);
        } else if (type.equalsIgnoreCase("physical")) {
            return new PhysicalCourse(courseName);
        } else {
            return null;
        }
    }
}
