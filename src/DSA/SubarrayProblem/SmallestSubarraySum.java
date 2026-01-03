package DSA.SubarrayProblem;

//Find the smallest subarray whose sum is greater than X.


public class SmallestSubarraySum {

    public static void main(String[] args) {

        int[] arr = {2, 3, 1, 2, 4, 3};
        int X = 7;
        System.out.println(minSubarrayLength(arr, X)); // Output: 2

    }

    private static int minSubarrayLength(int[] arr, int x) {
        int n = arr.length;
        int minlenght = Integer.MAX_VALUE;
        int left =0, sum =0;

        for (int i = 0; i < n; i++) {
            sum += arr[i];

            while (sum >x){
                minlenght = Math.min(minlenght, i-left+1);
                sum -=arr[left++];
            }


        }

        return (minlenght == Integer.MAX_VALUE) ? -1 : minlenght;

    }
}


//The subarrays with a sum > 7 are:
//
//        [4, 3] (sum = 7, length = 2) ✅
//
//        [2, 4, 3] (sum = 9, length = 3)
//
//        [3, 1, 2, 4] (sum = 10, length = 4)
//
//The smallest valid subarray is [4,3], so the answer is 2.



//Time Complexity: O(N) – Each element is processed at most twice.
//
//Space Complexity: O(1) – Only a few integer variables are used.

