public class Person {

    String first;
    String last;

    Person(String first, String last){ // Parent
        this.first = first;
        this.last = last;

    }
    void showName(){
        System.out.println(this.first + " " + this.last);
    }
}

