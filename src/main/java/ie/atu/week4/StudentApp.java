//Lab 3 Week 4 Stephen Duffy 08/10/2025
package ie.atu.week4;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Student> studentList = new ArrayList<>();

        System.out.print("How many students do you want to enter? ");
        int totalStudents = sc.nextInt();
        sc.nextLine(); // newline

        int count = 0;
        while (count < totalStudents) {
            System.out.print("Enter name: ");
            String name = sc.nextLine();

            String email;
            while (true) {
                System.out.print("Enter email: ");
                email = sc.nextLine().trim().toLowerCase(); // normalize for comparison
                boolean exists = false;
                for (Student s : studentList) {
                    if (s.getEmail().toLowerCase().equals(email)) {
                        exists = true;
                        break;
                    }
                }
                if (exists) {
                    System.out.println("This email already exists. Please try using a different email.");
                } else {
                    break;
                }
            }

            System.out.print("Enter course: ");
            String course = sc.nextLine();

            Student student1 = new Student();
            student1.setName(name);
            student1.setEmail(email);
            student1.setCourse(course);

            studentList.add(student1);
            count++;
        }

        // Print all students
        System.out.println("\nStudent List:");
        for (Student s : studentList) {
            System.out.println(s.toString());
        }

        sc.close();
    }
}