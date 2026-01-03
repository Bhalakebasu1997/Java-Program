package DSA.PairIntersectionProblems;

import java.util.Arrays;

//Find pairs in an array that sum to a given value (Target Sum Problem).
//Find all pairs with a given difference d (|a - b| = d).


public class TargetSumTwoPointer {

    public static void main(String[] args) {

        int[] arr = {2, 7, 4, -1, 8, 3};
        int target = 3;
        findPairsaddarra(arr, target); // Output: (2, 4) and (-1, 7)

    }

    private static void findPairsaddarra(int[] arr, int target) {

        Arrays.sort(arr);

        // sum to a given value
        //        int left =0, right = arr.length-1;
//        while (left <  right){
//            int sum = arr[left] + arr[right];
//            if(sum == target){
//                System.out.println("Pair (" + arr[left] + ", " + arr[right] + "");
//                left++;
//                right--;
//            } else if (sum < target) {
//                left++; // increase
//            }else {
//                right --; // Decrease
//            }
//        }



        int left = 0, right=1;
        int n = arr.length;
        while (right< n){
            int diff = arr[right] - arr[left];

            if(diff ==target){
                System.out.println("pair (" + arr[left] + ", " + arr[left]+ " ");
                left++;
                right++;
            } else if (diff <= target) {
                right++;
            }else {
                left++;
            }

            //Ensure left != right
            if(left == right){
                right++;
            }
        }

    }
}

//Approach	Time Complexity	Space Complexity	Best for
//Brute Force	O(N²)	O(1)	Small arrays
//HashSet (O(N))	O(N)	O(N)	Large arrays, fast lookup
//Two Pointer (O(N log N))	O(N log N)	O(1)	Sorted arrays or space-efficient solutions