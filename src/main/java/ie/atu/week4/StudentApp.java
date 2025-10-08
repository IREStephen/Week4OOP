package ie.atu.week4;
import ie.atu.week4.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentApp {
    public static void main(String[] args) {
        int count = 0;
        Scanner sc = new Scanner(System.in);
        List<Student> studentList = new ArrayList<Student>();
        new Student();

        System.out.println("Please enter the number of students: ");
        int totalStudents = sc.nextInt();
        sc.nextLine();

        while (count < totalStudents)
        {
            System.out.println("Please enter your name:" ); //enter name
            String name = sc.nextLine();
            System.out.println("Please enter your email:" ); //enter email
            String email = sc.nextLine();
            System.out.println("Please enter your studentId:" ); //enter ID
            String studentId = sc.nextLine();
            Student student1 = new Student();
            student1.setName(name);
            student1.setEmail(email);
            student1.setStudentId(studentId);
            studentList.add(student1);
            count++;
            //count
        }

    }
}