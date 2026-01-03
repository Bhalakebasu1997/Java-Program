package DSA.AdvancedOptimizationBasedProblems;

import java.util.ArrayList;
import java.util.List;

// Find all subarrays with a product less than P.
public class SubarraysWithProductLessThanP {

    public static void main(String[] args) {
        int[] arr = {10, 5, 2, 6};
        int P = 100;
        List<List<Integer>> result = findSubarrays(arr, P);

        System.out.println("Subarrays with product < " + P + ": " + result);
    }

    // Function to find all subarrays with product less than P
    private static List<List<Integer>> findSubarrays(int[] arr, int P) {
        List<List<Integer>> result = new ArrayList<>();
        int left = 0;
        int product = 1;

        for (int right = 0; right < arr.length; right++) {
            product *= arr[right];

            // Shrink the window if the product exceeds P
            while (left <= right && product >= P) {
                product /= arr[left++];
            }

            // Collect all subarrays ending at 'right'
            List<Integer> tempList = new ArrayList<>();
            for (int i = right; i >= left; i--) {
                tempList.add(0, arr[i]); // Add at start to maintain order
                result.add(new ArrayList<>(tempList));
            }
        }

        return result;
    }
}
