package task1;
import java.util.ArrayList;
 
public class StudentManager {
      ArrayList<Student> students = new ArrayList<>() ;

      public void add_student(Student s){
        students.add(s);
        System.out.println("Student added successfully.");
      }

      public void remove_student(long id){
        for(Student t : students){
            if(t.get_id() == id) {
                students.remove(t);
                System.out.println("Student removed successfully.");
                return ;
            }
        }
         System.out.println("Student not found.");

      }

      public void showAllStudents(){
        if(students.isEmpty()) {
            System.out.println("No students available.");
            return ;
        }
        for(Student t : students){
             t.display_info();
            }
      }

      public void searchById(long id){
        
        for(Student t : students){
             if(t.get_id() == id) {
                t.display_info();
                return ;
             }
            }
            System.out.println("No students available.");
      }

    public void topStudent(){
        if(students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }
        Student top = students.get(0);
        for(Student t : students){
             if(t.gpa > top.gpa) {
                top = t ;
             }
            }
            System.out.println("Top Student:");
            top.display_info();
        
    }
}
