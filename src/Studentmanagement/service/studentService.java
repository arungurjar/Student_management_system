package Studentmanagement.service;

import Studentmanagement.model.Student;
import Studentmanagement.repository.studentRepository;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class studentService {
   // studentService service = new studentService();

    public studentRepository repository;

    public studentService(studentRepository repository){
        this.repository = repository;
    }

    // Add student
    public void addStudent(Student student){
        Student existingStudent = repository.findById(student.getId());
        if (existingStudent != null) {
            System.out.println("Student Id already exist!");
            return;
        }

            repository.save(student);
            System.out.println("Student added successfully");

    }

    //Update student

    public boolean updateStudent(
            int id,
            String name,
            String email,
            String course,
            Double marks ){

        Student student = repository.findById(id);
        if(student == null) {
            System.out.println("Student not found!");
            return false;
        }
         if(name != null ){
             student.setName(name);
         }
         if(email != null){
             student.setEmail(email);
         }
         if(course != null){
             student.setCourse(course);
         }
         if(marks != null){
             student.setMarks(marks);
         }
        System.out.println("Student details updated");
return true;
    }


    //find student by id
    public void findStudentById(int id){
        System.out.println("Student found");
        repository.findById(id);

    }


    // find all students

    public List<Student> viewAllStudents(){
        if(repository.findAll().isEmpty()){
            System.out.println("List is empty");
            return null;
        }
         System.out.println("All listed students");
        return repository.findAll();
     }


     // remove student
    public void removeStudent(int id){
        repository.deleteStudent(id);
    }

    //method to check a valid email format
    public  boolean isValidEmail(String email){
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }


    //Method for valid marks in range of 1 to 100
    public static double isValidMarks(Scanner scanner) {
        double marks;
        while (true) {
            try {
                marks = scanner.nextDouble();
                if (marks >= 1 && 100 >= marks) {
                    return marks;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid ! Enter number(1-100) only.");
                scanner.next();
            }
        }
    }
}