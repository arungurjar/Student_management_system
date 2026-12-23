package Studentmanagement;

import java.util.ArrayList;
import java.util.List;


public class StudentManagementSystem {

    private List<Student> students = new ArrayList<>();

    public static void main(String[] arg) {
        StudentManagementSystem system = new StudentManagementSystem();
        Student s1 = new Student(101, "Neeru babe", "naru@gmail.com", "Randipana", 120);
        Student s2 = new Student(102, "Goni", "jakkad@gmail.com", "Gaandmarai", 1000);
        system.addStudent(s1);
        system.addStudent(s2);
        system.viewStudent();


    }
    // add student

    public void addStudent(Student student) {
        students.add(student);
    }

    // view student
    public void viewStudent() {
        for (Student student : students) {
            System.out.println(student);
        }
    }

    // Search student
    public Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    // update student










}
