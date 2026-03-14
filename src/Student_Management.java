import javax.swing.*;
import java.util.Scanner;

public class Student_Management {
    public static void main(String[] args) {
        System.out.println("Welcome to Student Management App");
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("1. Add student");
            System.out.println("2. Remove student");
            System.out.println("3. Display students");
            System.out.println("4. Exit");

            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                //add student
                System.out.println("Enter name: ");
                String name = sc.nextLine();

                System.out.println("Enter phno: ");
                int phno = sc.nextInt();

                System.out.println("Enter city: ");
                String city = sc.next();

                Student st = new Student(name, phno, city);
                boolean ans = Student_Data.insertStudent_toDB(st);
                if (ans) {
                    System.out.println("Student is added");
                } else {
                    System.out.println("Something went wrong");
                }

            } else if (choice == 2) {
                //remove student
                System.out.println("Enter id of student to remove: ");
                int stuid = sc.nextInt();
                boolean f = Student_Data.delete(stuid);
                if (f) {
                    System.out.println("Student details deleted");
                } else {
                    System.out.println("Something went wrong cannot delete");
                }
            } else if (choice == 3) {
                //display
                Student_Data.showdetails();
            }
        } while (choice != 4);
    }
}
