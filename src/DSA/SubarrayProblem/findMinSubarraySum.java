package DSA.SubarrayProblem;

public class findMinSubarraySum {


    public static void main(String[] args) {

        int[] arr = {3, -4, 2, -3, -1, 7, -5};
        System.out.println("Smallest sum subarray: " + findMinSubarraySum(arr));


    }
    private static int  findMinSubarraySum(int[] arr){
        int minSoFar = Integer.MAX_VALUE;
        int minEndingHere =0;

        for (int num: arr){
            minEndingHere +=num;
//            to keep track of the smallest subarray sum found
            minSoFar=Math.min(minSoFar, minEndingHere);


//            If the current subarray sum (minEndingHere) becomes positive,
//            we reset it to 0 because a positive prefix sum won't contribute to a smaller sum.
            if(minEndingHere >0){
                minEndingHere = 0;
            }
        }
        return minSoFar;
    }
}
