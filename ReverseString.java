import java.util.*;

public class ReverseString {
    public static void main(String[] args) {
        
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the string to revrse");
        String str = sc.nextLine();

        String rev="";

        char ch;
        for(int i=0;i<str.length();i++){
            ch=str.charAt(i);
            rev= ch+rev;
           

        }
         System.out.println(rev);

        // for(int i=str.length()-1;i>=0; i--){
        //     rev= rev+ str.charAt(i);

        // }
        // System.out.println(rev);



        sc.close();


    }
    
}
