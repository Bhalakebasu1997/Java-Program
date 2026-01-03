package DSA.SubarrayProblem;

// ✅ If k is fixed → Sliding Window is best.
//✅ If you need multiple queries → Prefix Sum is useful.
//✅ If k is not given → Kadane’s Algorithm is the best.

//finds the maximum sum of any contiguous subarray of size k using the
//Sliding Window Technique other technique




public class maxSubarraySumKadane {

    public static void main(String[] args) {

        int maxSoFar = Integer.MIN_VALUE;
        int maxEndingHere = 0;

        int[] arr1 = {2, 1, 5, 1, 3, 2};
        int k = 3;


        System.out.println(maxSubarraySumBruteForce(arr1));
    }

    private static int maxSubarraySumBruteForce(int[] arr1) {
        int n = arr1.length;
//        if(n<k) throw new IllegalArgumentException("Array size must be at least k");
        int maxSoFar = Integer.MIN_VALUE, maxEndingHere =0;

        for(int num: arr1){
                maxEndingHere +=num;
                maxSoFar = Math.max(maxSoFar,maxEndingHere);

                if(maxEndingHere <0){
                    maxEndingHere =0;  // Reset if Negative
                }
        }
        return maxSoFar;
    }


}
