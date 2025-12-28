package oop;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Student name: ");
        String name = scanner.nextLine();
        System.out.print("Student age: ");
        int age = scanner.nextInt();
        System.out.print("Student alive (true/false): ");
        boolean alive = scanner.nextBoolean();

        scanner.nextLine();
        System.out.print("Student major: ");
        String major = scanner.nextLine();
        System.out.print("Student GPA: ");
        float gpa = scanner.nextFloat();

        scanner.nextLine();

        System.out.print("Student ID: ");
        String id = scanner.nextLine();

        Student student = new Student(name, age, alive, major, gpa, id);
        Human humanStudent = student;
        ILearn learnStudent = student;

        Employee employee = new Employee("Dana", 28, true, "Designer", 3500.0f);
        Human humanEmployee = employee;
        IWork workEmployee = employee;
        ILearn learnEmployee = employee;

        System.out.println(student.sayHello());
        System.out.println(student.getInfo());

        System.out.println(employee.sayHello());
        System.out.println(employee.getInfo());

        System.out.println(humanStudent.getInfo());
        System.out.println(humanEmployee.getInfo());

        learnStudent.study();
        learnStudent.exam();

        workEmployee.work();
        workEmployee.meet();

        learnEmployee.study();
        learnEmployee.exam();

        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Student count: " + Student.studentCount);

        student.setGpa(student.getGpa() + 0.2f);
        System.out.println("New GPA: " + student.getGpa());
        employee.setSalary(employee.getSalary() + 500);
        System.out.println("New salary: " + employee.getSalary());
    }
}
