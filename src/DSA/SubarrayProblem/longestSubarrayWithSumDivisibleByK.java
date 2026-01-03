package DSA.SubarrayProblem;

import java.util.HashMap;


//Find the longest contiguous subarray with a sum divisible by k.
public class longestSubarrayWithSumDivisibleByK {

    public static void main(String[] args) {
        int[] arr = {23, 2, 4, 6, 7};
        int k = 6;
        System.out.println("Length of Longest Subarray with Sum Divisible by " + k + ":"+ longestarrSubarrayWithSumDivisibleByK(arr, k));

    }

    private static int longestarrSubarrayWithSumDivisibleByK(int[] arr, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int prefixsum =0;
        int maxlength =0;

        map.put(0, -1);

        for (int i = 0; i < arr.length; i++) {
            // calculate running prefix sum
                prefixsum +=arr[i];
            // find remainder when divided by k
            int remainder = ((prefixsum % k)+ k) % k;

            // if this remainder has been seen before
            if(map.containsKey(remainder)){
                maxlength = Math.max(maxlength, i-map.get(remainder));
            }else {
                map.put(remainder, i);
            }

        }

        return maxlength;
    }
}
