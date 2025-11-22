public class Student extends Person{

    double gpa;

    Student(String first, String last, double gpa){ // constructor for Student
        super(first, last); // It inherits from the parent class
        this.gpa = gpa;
    }

    void showGPA(){
        System.out.println(this.first + " 's gpa is: " + this.gpa);
    }
}
