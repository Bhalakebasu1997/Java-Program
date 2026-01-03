package DSA.RotationsRearrangements;


// Move all zeros to the end while maintaining order.


import java.util.Arrays;

public class MoveZerosToEnd {

    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12, 0, 5};

        moveZeros(arr);
        System.out.println(Arrays.toString(arr));

    }

    private static void moveZeros(int[] arr) {
//        end side to zero comming
        int nonZeroIndex =0;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]!=0){
                int temp = arr[i];
                arr[i]=arr[nonZeroIndex];
                arr[nonZeroIndex]=temp;
                nonZeroIndex++;
//                System.out.println("NOnZeroIndex"+nonZeroIndex +"&"+ arr[nonZeroIndex]);
            }
        }


//        start side to zero comming
//        int n = arr.length-1;
//        for (int i = n; i>=0 ; i--) {
//            if(arr[i]!=0){
//                int temp = arr[i];
//                arr[i]=arr[n];
//                arr[n]=temp;
//                n--;
//            }
//
//        }

    }

}
