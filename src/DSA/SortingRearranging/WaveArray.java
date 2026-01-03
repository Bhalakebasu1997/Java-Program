package DSA.SortingRearranging;

import java.util.Arrays;

//Array is arranged in wave form (a[0] >= a[1] <= a[2] >= a[3]).

//Time Complexity: O(n), since we traverse the array once.
// Space Complexity: O(1), since swapping is done in-place.




public class WaveArray {

    public static void main(String[] args) {

//        int[] arr = {3, 6, 5, 10, 7, 20};
        int [] arr = {6,3,10,5,20,7};

        convertToWave(arr);
        System.out.println(Arrays.toString(arr));
        // Example Output: [6, 3, 10, 5, 20, 7]


    }

    private static void convertToWave(int[] arr) {
            int n = arr.length;

        for (int i = n-1; i>=0; i-=2) {
            // Swap adjacent elements to create a wave pattern
            swapvalue(arr, i, i-1);
        }


    }

    private static void swapvalue(int[] arr, int i, int i1) {
        int temp = arr[i];
        arr[i] = arr[i1];
        arr[i1] = temp;
    }
}
