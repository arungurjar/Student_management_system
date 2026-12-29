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
         repository.save(student);
    }
}
