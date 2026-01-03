package DSA.AdvancedOptimizationBasedProblems;

import java.util.Arrays;


// Find the k-th smallest or largest element in an array (QuickSelect or Heap).
public class KthElement {

    public static void main(String[] args) {
        int[] arr = {7, 10, 4, 3, 20, 15};
        int k = 3;

        System.out.println("K-th Smallest Element: " + findKthSmallestSorting(arr, k));
        System.out.println("K-th Largest Element: " + findKthLargestSorting(arr, k));
    }

    private static int findKthLargestSorting(int[] arr, int k) {
        Arrays.sort(arr);
        return arr[arr.length-k];
    }

    private static int findKthSmallestSorting(int[] arr, int k) {

        Arrays.sort(arr);
        return arr[k-1];
    }
}
//Time Complexity: O(n log n) (Sorting is the bottleneck)
//
//Space Complexity: O(1)
//
