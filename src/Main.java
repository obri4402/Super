public class Main {

    public static void main(String[] args){

        // super = Refers to the parent class (subclass <- superclass)
        //         Used in constructors and method overriding
        //         Calls the parent constructor to initialize attributes

        Person person = new Person("Aubrey", "Nastor");
        Student student = new Student("Joji", "Nastor", 2.75);
        Employee employee = new Employee("Tofu", "Nastor", 30);

        person.showName(); // Method to Person class
        System.out.println(student.gpa);

        System.out.println();
        student.showGPA(); // Method from Student class
        System.out.println();
        employee.showEmployee(); // Method from Employee class


    }
}
