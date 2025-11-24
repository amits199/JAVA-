
class Employee1 {

    int salary;
    String name;

    public int getSalary() {
        return salary;
    }

    public String getName() {
        return name;

    }

    public void setName(String n) {
        name = n;

    }

}

public class PracticeOops {
    public static void main(String[] args) {

        Employee1 amit = new Employee1();
        amit.setName("Amit Raj Singh");

        System.out.println(amit.getName());

    }

}
