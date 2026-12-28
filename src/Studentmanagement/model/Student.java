package Studentmanagement.model;

public class Student {
    private String name ;
    private int id;
    private String email;
    private String course;
    private double marks;

    public Student(int id,String name,String email,String course,double marks){
        this.id = id;
        this.name= name;
        this.email = email;
        this.course= course;
        this.marks = marks;
    }

    // getters
    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public String getCrouse(){
        return course;
    }

    public double getMaks(){
        return marks;
    }


    // setters

    public void setName(String name){
        this.name=name;
    }

    public void setEmail(String email){
        this.email=email;
    }

    public void setCourse(String course){
        this.course = course;
    }

    public void setMarks(double marks){
        this.marks = marks;
    }

    // to string because sout calls classs.toString internally when printing object gives classname@hexadecimalhashcode

    public String toString(){
        return " Student Id :"+id+
                "\n Name : "+name+
                "\n Email : "+email+
                "\n Course : "+course+
                "\n Marks : "+marks+
                "\n";
    }

    public static void main(String [] arg){

        Student s1 = new Student(101,"Goni","jakkad@gmail.com","Gaandmarai",1000);
        System.out.println(s1);



    }
}
