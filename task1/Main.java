package task1;
import java.util.Scanner;
public class Main{

    public static void main(String[] args){

        StudentManager manager = new StudentManager() ;
        Scanner input = new Scanner(System.in);

        int choice = 0 ;

        //display menu 

        do
        {
             
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Show All Students");
            System.out.println("4. Top Student");
            System.out.println("5. Search by ID");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

        choice = input.nextInt() ;

         switch(choice)
         {
            case 1 :
                String name ;
                long id ;
                int n ;

                System.out.print("Name: ");
                name = input.next();

                System.out.print("ID: ");
                id = input.nextLong();

                System.out.print("Number of grades: ");
                n = input.nextInt();

                double [] grades = new double[n+1] ;
                
                for(int i=1 ; i<= n ; i++){
                    System.out.print("Grade " + i + ": ");
                    grades[i] = input.nextDouble();
                }


                Student st = new Student(name, id,grades) ;
                manager.add_student(st);
                break ;
            case 2 :

                System.out.print("ID:");
                id = input.nextLong();
                manager.remove_student(id);
                break ;
            case 3 :
                manager.showAllStudents();
                break;
            case 4 :
                manager.topStudent();
                break;
            case 5 :
                System.out.print("ID:");
                id = input.nextLong();
                manager.searchById(id);
                break;
            case 6:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
           }
       }while(choice != 6);

    }
}