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
    public static void main(String[] arg){
    }

}
