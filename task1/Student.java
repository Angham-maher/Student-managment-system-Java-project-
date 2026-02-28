package task1;

public class Student {
    String name ;
    private long  id ;
    double gpa ;
    double [] grades ;

    public Student(String name , long id  , double [] grades  ){
        this.name = name ;
        this.id = id ;
        this.grades = grades ;
        Gpa_calc();
    }

    public long get_id(){
        return id ;
    }
    

    private double gradeToPoint(double grade) {
        if (grade >= 90) return 4.0;
        else if (grade >= 85) return 3.7;
        else if (grade >= 80) return 3.3;
        else if (grade >= 75) return 3.0;
        else if (grade >= 70) return 2.7;
        else if (grade >= 65) return 2.3;
        else if (grade >= 60) return 2.0;
        else return 0.0;
    }

    private void Gpa_calc() {
        double sum = 0;
        for (double g : grades) {
            sum += gradeToPoint(g);
        }
        gpa = sum / grades.length;
    }

    public void display_info(){
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("GPA: " + gpa);
        System.out.println("-------------------");
    }
        


}
