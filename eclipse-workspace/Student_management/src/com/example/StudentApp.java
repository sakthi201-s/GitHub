package com.example;

import java.util.*;

public class StudentApp {
    static class Student {
        String id;
        String name;
        int age;

        Student(String id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }

        @Override
        public String toString() {
            return id + " - " + name + " (Age: " + age + ")";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\n===== Student Management Menu =====");
            System.out.println("1. Add Student");
            System.out.println("2. List Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1 -> {
                    System.out.print("Enter ID: ");
                    String id = sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    students.add(new Student(id, name, age));
                    System.out.println("Student added!");
                }

                case 2 -> {
                    System.out.println("\n--- Student List ---");
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        for (Student s : students) {
                            System.out.println(s);
                        }
                    }
                }

                case 3 -> {
                    System.out.print("Enter ID to search: ");
                    String searchId = sc.nextLine();
                    boolean found = false;

                    for (Student s : students) {
                        if (s.id.equals(searchId)) {
                            System.out.println("Found: " + s);
                            found = true;
                            break;
                        }
                    }
                    if (!found) System.out.println("Student not found!");
                }

                case 4 -> {
                    System.out.print("Enter ID to update: ");
                    String updateId = sc.nextLine();
                    boolean updated = false;

                    for (Student s : students) {
                        if (s.id.equals(updateId)) {
                            System.out.print("Enter new name: ");
                            s.name = sc.nextLine();
                            
                            System.out.print("Enter new age: ");
                            s.age = sc.nextInt();
                            sc.nextLine();

                            System.out.println("Student updated!");
                            updated = true;
                            break;
                        }
                    }
                    if (!updated) System.out.println("Student not found!");
                }

                case 5 -> {
                    System.out.print("Enter ID to delete: ");
                    String deleteId = sc.nextLine();

                    boolean removed = students.removeIf(s -> s.id.equals(deleteId));

                    if (removed) System.out.println("Student deleted!");
                    else System.out.println("Student not found!");
                }

                case 0 -> {
                    System.out.println("Exiting... Thank you!");
                    return;
                }

                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }
}