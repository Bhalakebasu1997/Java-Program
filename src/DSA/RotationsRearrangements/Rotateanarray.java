package DSA.RotationsRearrangements;

import java.util.Arrays;

public class Rotateanarray {

//    Rotate an array by k positions (left or right).

//     Time Complexity: O(n), since we perform three O(n) reversals.
// Space Complexity: O(1), since the rotation is done in-place.



    public static void main(String[] args) {

        int[] arr1 = {1, 2, 3, 4, 5, 6, 7};
        int[] arr2 = {1, 2, 3, 4, 5, 6, 7};

        rotateRightvalue(arr1, 2);
        rotateLeftvalue(arr2, 4);
        System.out.println("Right Rotated: " + Arrays.toString(arr1));
        System.out.println("left Rotated: " + Arrays.toString(arr2));

        // Output: [5, 6, 7, 1, 2, 3, 4]


    }

    private static void rotateLeftvalue(int[] arr2, int k) {
        int n = arr2.length;
        k = k % n;
        System.out.println(k);
        reversea(arr2, 0, k-1);
        reversea(arr2, k, n-1);
        reversea(arr2, 0, n-1);

    }

    private static void rotateRightvalue(int[] arr1, int k) {

        int n = arr1.length;
//        k = k % n;
        System.out.println(k);
        reversea(arr1, 0, n-1);
        reversea(arr1, 0, k-1);
        reversea(arr1, k, n-1);
    }

    private static void reversea(int[] arr1, int start, int end) {
        while (start<end){
            int temp = arr1[start];
            arr1[start] =arr1[end];
            arr1[end] = temp;
            start++;
            end--;
        }
    }
}
