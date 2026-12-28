package Studentmanagement;

import Studentmanagement.model.Student;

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
        System.out.println("Student is added successfully! ");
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
                System.out.println(student);
                return student;
            }
        }
        return null;
    }

    // delete  student
public boolean deleteStudent(int id){
        for(Student student: students){
            if(student.getId()==id){
                students.remove(student);
                System.out.println("Student deleted successfully! ");
                return true;
            }
        }
return false;
}

// update student
    public boolean updateStudent(
            int id,
            String name,
            String email,
            String course,
            Double marks)
    {
        Student student = findStudentById(id);
        if(student==null){
            System.out.println("Student not found !");
return false;
        }else{
            if(name != null) {
                student.setName(name);
            }
            if(email != null) {
                student.setEmail(email);
            }
            if(course != null) {
                student.setCourse(course);
            }
            if(marks != null) {
                student.setMarks(marks);
            }
        }
        System.out.println("Student details are updated.");
        return true;

    }







}
