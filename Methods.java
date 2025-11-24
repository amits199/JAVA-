public class Methods {

    // static int sum(int x,int y){
    // int a = x + y;
    // return a;
    // }

    static void change(int[] arr) {
        arr[1] = 77;

    }

    public static void main(String[] args) {

        // int val=sum(5,7);
        // System.out.println(val);

        // int arr[] = { 3, 4, 67, 89 };
        // change(arr);

        // System.out.println(arr[1]);
       
       pattern1(9);
    }


    static void pattern1(int n){
        

        for(int i=0;i<=n;i++){
            for(int j=0;j<i;j++){
                System.out.print("*");

            }
            System.out.println();
        }   

    }

}
