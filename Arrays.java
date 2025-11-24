// Multi Dimensional Arrays

// Add 2D Array 

public class Arrays {

    public static void main(String[] args) {

        // int [][] mat1 ={{1, 2, 3},
        // {4, 5, 6}};

        // int [][] mat2 ={{3, 8, 9},
        // {2, 7, 5}};

        // int [][] result ={{0, 0, 0},
        // {0, 0, 0 }} ;

        // for(int i=0;i<mat1.length;i++){
        // for (int j=0;j<mat1[i].length;j++){

        // result[i][j]=mat1[i][j] + mat2[i][j];
        // System.out.print(result[i][j] + " ");

        // }
        // System.out.println("");

        // Maximum Number in Array

        // int arr[] = { 1, 4, 7, 8, 89, 56, 45 };
        // int max = 0;

        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] > max) {
        // max = arr[i];
        // }
        // }
        // System.out.println(max);

        // Check Array is Sorted

        int[] arr = { 1, 34, 56, 4, 99, 2 };

        // Check if array is sorted in non-decreasing (ascending) order
        boolean sorted = true;

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                sorted = false;
                break;
            }
        }

        if (sorted) {
            System.out.println("Array is sorted");
        } else {
            System.out.println("Array is not sorted");
        }

    }

}
