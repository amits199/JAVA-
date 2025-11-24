
class Employee { // Creatin a class
    int id;                     // id is attribute 
    String name;                // name is attribute

    // Method for Printing Attributes to be called in main()
    public void Details() {
        System.out.println("My id is " + id);
        System.out.println("My Name is " + name);

    }
}

public class OOPs {

    public static void main(String[] args) {

        Employee Amit = new Employee(); // Instatntating a new Employee Object
        Employee Veer = new Employee();

        // Setting Attributes
        Amit.id = 12;
        Amit.name = "Amit Raj";

        Veer.id = 15;
        Veer.name = "Veer Das";


       // System.out.println(Veer.id);

        // priting Attributes
        Amit.Details();
        Veer.Details();

    }

}
