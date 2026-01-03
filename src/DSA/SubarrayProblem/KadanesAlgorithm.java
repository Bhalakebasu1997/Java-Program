package DSA.SubarrayProblem;

public class KadanesAlgorithm {

    // Find the subarray with the maximum sum (Kadane’s Algorithm).



    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("Maximum Subarray Sum: " + maxSubarraySum(arr));

    }

    private static int maxSubarraySum(int[] arr) {

        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;

        for (int num : arr) {
            currSum += num;
            maxSum = Math.max(maxSum, currSum);


            if (currSum < 0) {
                currSum = 0;
            }
        }

        return maxSum;


    }
}
