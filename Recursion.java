public class Recursion {

    //factorial

    static int fact(int n) {

        if (n == 1 || n == 0) {
            return 1;

        } else {
            return n * fact(n - 1);
        }

    }

    //Sum using recursion

    static int recSum(int x) {

        if (x == 1) {
            return 1;

        } else {
            return x + recSum(x - 1);
        }

    }


    //Star Pattern

    static void pat(int x) {

        // x=5;
        for (int i = 0; i <= x; i++) { // i is for rows
            for (int j = x; j > i; j--) { // j is for printing stars

                System.out.print("*");

            }
            System.out.println();

            /*
             * static void printPattern(int n) {
             * for(int i = n; i >= 1; i--) {
             * for(int j = 1; j <= i; j++) {
             * System.out.print("*");
             * }
             * System.out.println();
             * }
             * }
             */

        }
    }


    // Fibonacci Series sum

    
      static int fibo(int a){

        if(a==1){
            return 0;
        } else if (a==2) {
            return 1;
        } else {
            return fibo(a-1) + fibo(a-2);
        }

    }


    public static void main(String[] args) {

        // System.out.println(recSum(9));

        // int n = 5;
        // System.out.println(fact(n));

        // pat(5);

        System.out.println(fibo(7));

        // Fibo

    }

  
}
