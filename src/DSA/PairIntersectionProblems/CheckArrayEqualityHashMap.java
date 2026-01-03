package DSA.PairIntersectionProblems;

import java.util.Arrays;

// Check if two arrays are equal (contain the same elements in any order).

public class CheckArrayEqualityHashMap {

    public static void main(String[] args) {

        int[] arr1 = {1, 2, 3, 4, 5, 2};
        int[] arr2 = {5, 4, 3, 2, 1, 2};

        System.out.println(areArraysaddEqual(arr1, arr2)); // Output: true
    }

    private static boolean areArraysaddEqual(int[] arr1, int[] arr2) {

        if (arr1.length != arr2.length) {
            return false; // Different sizes mean they cannot be equal
        }

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2);


        //or
//        HashMap<Integer, Integer> freqMap = new HashMap<>();
//        // Count frequency of each element in arr1
//        for (int num : arr1) {
//            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
//        }
//        // Reduce frequency for each element in arr2
//        for (int num : arr2) {
//            if (!freqMap.containsKey(num)) {
//                return false; // Element not found
//            }
//            freqMap.put(num, freqMap.get(num) - 1);
//            if (freqMap.get(num) == 0) {
//                freqMap.remove(num);
//            }
//        }
//        return freqMap.isEmpty(); // If empty, arrays are equal

    }


}


//Comparison of Approaches
//Approach	Time Complexity	Space Complexity	Best For
//Sorting (O(N log N))	O(N log N + M log M)	O(1)	Small/Medium Arrays
//HashMap (O(N)) ✅	O(N + M)	O(N)	Large Arrays

