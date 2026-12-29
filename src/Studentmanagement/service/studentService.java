package Studentmanagement.service;

import Studentmanagement.model.Student;
import Studentmanagement.repository.studentRepository;

public class studentService {
   // studentService service = new studentService();

    public studentRepository repository;

    public studentService(studentRepository repository){
        this.repository = repository;
    }

    public void addStudent(Student student){
        Student existingStudent = repository.findById(student.getId());
        if (existingStudent != null) {
            System.out.println("Student Id already exist!");
            return;
        }

            repository.save(student);
            System.out.println("Student added successfully");

    }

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
}
