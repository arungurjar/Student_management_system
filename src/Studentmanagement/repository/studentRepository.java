package Studentmanagement.repository;

import Studentmanagement.model.Student;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class studentRepository {

    private List<Student> students = new ArrayList<>();

    // add student to arraylist
    public void save(Student student){
        students.add(student);
    }

//view all students
    public List<Student> findAll(){
        for(Student student : students){
            System.out.println(student);
        }
        return students;
    }

    // delete student
    public boolean deleteStudent(int id){
        Iterator<Student> iterator = students.iterator();
        while(iterator.hasNext()){
            Student student = iterator.next();
            if(student.getId()== id){
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    // find student by Id
    public Student findById(int id){
        for(Student student : students){
            if(student.getId() == id){
                System.out.println(student);
                return student;
            }
        }
        return null;
    }

    public static void main(String[] arg){
        studentRepository repo = new studentRepository();

        Student s1 = new Student(101, "Neeru babe", "naru@gmail.com", "Randipana", 120);
        repo.save(s1);
   // */
    }

}
