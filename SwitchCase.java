import java.util.*;

public class SwitchCase {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age ");
        int age = sc.nextInt();

        switch(age){
            case 18:
            System.out.println("You are adult");
            break;

            case 30:
            System.out.println("You are associate");
            break;

            case 40:
            System.out.println("You are manager");
            break;

            default:
            System.out.println("Enjoy the life");


        
        }
 


    }
}
