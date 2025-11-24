import java.util.Scanner;
public class ConditionalPr {

    public static void main(String[] args) {
        

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter marks in maths ");
        int maths= sc.nextInt();

        System.out.println("Enter Marks in sciencce ");
        int sci=sc.nextInt();

        System.out.println("Enter marks in english ");
        int eng = sc.nextInt();


        if(maths>=33 && sci >=33 && eng>=33 && (maths+sci+eng)/3>=40){
            System.out.println("You are pass");

        }
        else{
            System.out.println("You are fail");
        }
    }
    
}
