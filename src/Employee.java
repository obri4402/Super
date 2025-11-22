public class Employee extends Person{

    int salary;

    Employee(String first, String last, int salary){
        super(first,last);
        this.salary = salary;
    }
    void showEmployee(){

        System.out.println("The salary of the employee named "
                            + this.first + " "
                            + this.last + " is $" + this.salary);
    }
}
