package DSA.SortingRearranging;

import java.util.Arrays;

//Rearrange an array so that arr[i] = i if possible, else -1.

public class RearrangeArray {
    public static void main(String[] args) {


        int[] arr = {2, -1, 4, 1, -1, 3};
        rearrange(arr);
        System.out.println(Arrays.toString(arr));
        // Output: [-1, 1, 2, 3, 4, -1]

    }

    private static void rearrange(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {
            while (arr[i] != i && arr[i] >= 0 && arr[i] < n && arr[i] != arr[arr[i]]) {
                swap(arr, i, arr[i]);
            }
        }

        // Replace missing elements with -1
        for (int i = 0; i < n; i++) {
            if (arr[i] != i) {
                arr[i] = -1;
            }
        }


    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

}
