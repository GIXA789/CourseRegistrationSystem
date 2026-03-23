/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package courseregistrationsystem;

public class MainApp {
    public static void main(String[] args) {

        System.out.println("=== Singleton Pattern ===");
        RegistrationManager manager1 = RegistrationManager.getInstance();
        RegistrationManager manager2 = RegistrationManager.getInstance();

        System.out.println("manager1 == manager2 : " + (manager1 == manager2));

        System.out.println("\n=== Factory Method Pattern ===");
        Course c1 = CourseFactory.createCourse("online", "Java Programming");
        Course c2 = CourseFactory.createCourse("physical", "Database Systems");

        manager1.addCourse(c1);
        manager1.addCourse(c2);

        manager2.displayRegistrations();
    }
}