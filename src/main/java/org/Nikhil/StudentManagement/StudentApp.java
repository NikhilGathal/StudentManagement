package org.Nikhil.StudentManagement;

import java.util.Scanner;

public class StudentApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();
        int choice;
        do {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Get Student By ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    service.addStudent(new Student(id, name, age));
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    service.getAllStudents().forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int getId = sc.nextInt();
                    sc.nextLine();
                    Student s = service.getStudentById(getId);
                    System.out.println(s != null ? s : "Student not found!");
                    break;

                case 4:
                    System.out.print("Enter ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new Name: ");
                    String newName = sc.nextLine();
                    System.out.print("Enter new Age: ");
                    int newAge = sc.nextInt();
                    sc.nextLine();
                    boolean updated = service.updateStudent(updateId, newName, newAge);
                    System.out.println(updated ? "Updated successfully!" : "Student not found!");
                    break;

                case 5:
                    System.out.print("Enter ID to delete: ");
                    int deleteId = sc.nextInt();
                    sc.nextLine();
                    boolean deleted = service.deleteStudent(deleteId);
                    System.out.println(deleted ? "Deleted successfully!" : "Student not found!");
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);

        sc.close();
    }
}

