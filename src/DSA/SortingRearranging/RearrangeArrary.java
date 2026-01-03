package DSA.SortingRearranging;

import java.util.Arrays;
//Rearrange an array so that arr[i] becomes arr[arr[i]].

// Time Complexity: O(n), since we traverse the array twice.
//         Space Complexity: O(1), since we modify the array in-place.


public class RearrangeArrary {

    public static void main(String[] args) {
        int[] arr = {3, 2, 0, 1};
        rearrange(arr);
        System.out.println(Arrays.toString(arr));
        // Output: [1, 0, 3, 2]
    }

    public static void rearrange(int[] arr) {
        int n = arr.length;

        // Step 1: Encode both old and new values in arr[i]
        for (int i = 0; i < n; i++) {
            arr[i] = arr[i] + (arr[arr[i]] % n) * n;
        }

        // Step 2: Decode the new values
        for (int i = 0; i < n; i++) {
            arr[i] = arr[i] / n;
        }
    }

}
