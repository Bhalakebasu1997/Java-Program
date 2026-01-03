package DSA.PairIntersectionProblems;

import java.util.HashSet;

// Find the intersection and union of two arrays.

public class Unin {
    public static void main(String[] args) {

        int[] arr1 = {1, 2, 3, 4, 5, 6};
        int[] arr2 = {4, 5, 6, 7, 8};
        findUnion(arr1, arr2); // Output: [1, 2, 3, 4, 5, 6, 7, 8]
    }

    private static void findUnion(int[] arr1, int[] arr2) {

        HashSet<Integer> unionSet = new HashSet<>();

        for (int num : arr1){
            unionSet.add(num);
        }

        for (int num: arr2){
            unionSet.add(num);
        }

        System.out.println(unionSet);
    }
}


//Time Complexity: O(N + M)
//
//Space Complexity: O(N + M) (due to HashSet storage)

