package Studentmanagement;

import Studentmanagement.model.Student;
import Studentmanagement.repository.studentRepository;
import Studentmanagement.service.studentService;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    //operation or main menu
    public static void main(String[] arg){
        studentRepository repository = new studentRepository();
        studentService service = new studentService(repository);

        System.out.println("╔════════════════════════════════╗");
        System.out.println("║   STUDENT MANAGEMENT SYSTEM    ║");
        System.out.println("╠════════════════════════════════╣");
        System.out.println("║  1. ADD STUDENT                ║");
        System.out.println("║  2. DELETE STUDENT             ║");
        System.out.println("║  3. UPDATE STUDENT             ║");
        System.out.println("║  4. VIEW ALL STUDENT           ║");
        System.out.println("║  5. FIND STUDENT               ║");
        System.out.println("║  6. EXIT                       ║");
        System.out.println("╚════════════════════════════════╝");

        Scanner scanner = new Scanner(System.in);

        StudentManagementSystem system = new StudentManagementSystem();


        boolean running = true;
        while(running) {

            System.out.println("Enter your choice...");
            int choice ;

            while(!scanner.hasNext()){
            System.out.println("Invalid input ! Enter a valid number ");
            scanner.next();
        }
        choice = scanner.nextInt();



           switch(choice){
               case 1:
                   System.out.println(" 1. ADD STUDENT ");
                   System.out.println("Enter student Id :");
                   int newId = getValidInt(scanner);         //scanner.nextInt();


                   scanner.nextLine();
                   // to consume leftover "\n" always should do after switching nextint() or other to nextLine()

                   System.out.println("Enter student Name :");
                   String name = validStringName(scanner);

                   System.out.println("Enter student Email :");
                   String email ;     //    = scanner.next();
                   while(true){

                       email = scanner.nextLine();
                       if(isValidEmail(email)){
                           break;
                       }
                       System.out.println("Please enter a valid email !");
                   }

                   scanner.nextLine();
                   System.out.println("Enter student Course :");
                   String course = validStringName(scanner);

                   System.out.println("Enter student Marks :");
                   double marks = isValidMarks(scanner);


                   Student student = new Student(newId,name,email,course,marks);
                   service.addStudent(student);
                   break;

               case 2:
                   System.out.println(" 2. DELETE STUDENT ");

                   System.out.println("Enter Student Id : ");
                   int deleteId = getValidInt(scanner);         //scanner.nextInt();
                   system.findStudentById(deleteId);

                   system.deleteStudent(deleteId);
                   break;

               case 3:
                   System.out.println(" 3. UPDATE STUDENT ");

                   System.out.println("Enter student Id to be updated : ");
                   int updateId = getValidInt(scanner);    //scanner.nextInt();

                   scanner.nextLine();

                   System.out.println("Enter new name / press enter for old : ");
                   String updateName = scanner.nextLine();

                   System.out.println("Enter new email / press enter for old : ");
                   String updateEmail ;// = scanner.next();

                   while(true) {

                           updateEmail = scanner.nextLine();
                           if(updateEmail.isEmpty()){
                               break;
                           }
                          else if (isValidEmail(updateEmail)) {
                               break;
                           }
                           System.out.println("Please enter a valid email!");

                   }

                   System.out.println("Enter new course / press enter for old : ");
                   String updateCourse = scanner.nextLine();

                   System.out.println("Enter new marks / press enter for old : ");
                   String marksInput = scanner.nextLine();

                   Double updateMarks = null;
                   if(!marksInput.isEmpty() ){
                       try {
                           updateMarks = Double.parseDouble(marksInput);

                       }catch(NumberFormatException e){
                           System.out.println("Enter a valid number ! ");
                       }
                   }


                   system.updateStudent(
                           updateId,
                           updateName.isEmpty() ? null : updateName,
                           updateEmail.isEmpty() ? null :updateEmail,
                           updateCourse.isEmpty() ? null : updateCourse,
                           updateMarks
                   );
                   break;

               case 4 :
                   System.out.println(" 4. VIEW ALL STUDENTS ");
                   system.viewStudent();
                   System.out.println("All listed students...");
                   break;


               case 5:
                   System.out.println(" 5. FIND STUDENT");

                   System.out.println("Enter student Id you wanted to find : ");
                   int findId = getValidInt(scanner);         //scanner.nextInt();

                   system.findStudentById(findId);
                   break;


               case 6:
                   System.out.println(" 6. Exit");

                   System.out.println("System is exiting...");

                   running = false;
                   break;

               default:
                   System.out.println("Invalid choice enter again ! ");

           }


       }

       scanner.close();
    }



    // method to handle invalid input int / input mismatch exception

    public static int getValidInt(Scanner scanner){
        while(true){
            try{
                return scanner.nextInt();
            }catch(InputMismatchException e){
                System.out.println("Enter a valid integer...");
                scanner.nextLine();
            }
        }
    }

    // method to handle string valid values
    private static String validStringName(Scanner scanner) {

        while (true) {
            String name = scanner.nextLine();

            if (name.isEmpty()) {
                System.out.println("Can not be empty!");
            }
            else if (!name.matches("[a-zA-Z ]+")) {
                System.out.println("Enter a valid name.");
            }
            else {

                return name;
                }
        }

    }



    //method to check a valid email format
    private static boolean isValidEmail(String email){
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }

    //Method for valid marks in range of 1 to 100
    private static double isValidMarks(Scanner scanner) {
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