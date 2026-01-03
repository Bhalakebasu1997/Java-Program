package DSA.AdvancedOptimizationBasedProblems;

import java.util.HashMap;

//Find the longest contiguous subarray with equal 0s and 1s.

public class LongestEqualZeroOneSubarray {

    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 1, 1, 0, 0};
        System.out.println("Longest Subarray Length: " + findMaxLength(arr));
    }

    private static int findMaxLength(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int maxLength = 0, sum = 0;

        // Initialize sum = 0 at index -1 (handles full array cases)
        map.put(0, -1);

        for (int i = 0; i < arr.length; i++) {
            // Convert 0 to -1
            sum += (arr[i] == 0) ? -1 : 1;

            // If sum exists in the map, update maxLength
            if (map.containsKey(sum)) {
                maxLength = Math.max(maxLength, i - map.get(sum));
            } else {
                // Store first occurrence of the sum
                map.put(sum, i);
            }
        }

        return maxLength;
    }

}
