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

    // delete  student
public boolean deleteStudent(int id){
        for(Student student: students){
            if(student.getId()==id){
                students.remove(student);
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
            double marks)
    {
        Student student = findStudentById(id);
        if(student==null){
            System.out.println("Student not found !");
return false;
        }else{
            student.setName(name);
            student.setEmail(email);
            student.setCourse(course);
            student.setMarks(marks);
        }
        return true;
    }







}
