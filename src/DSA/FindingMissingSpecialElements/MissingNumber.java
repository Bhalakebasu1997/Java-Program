package DSA.FindingMissingSpecialElements;

// If an array contains numbers from 1 to n (with one missing), find the missing number.
// O(n), O(1);

public class MissingNumber {

    public static void main(String[] args) {

        int[] arr = {1, 2, 4, 5, 6}; // Missing 3
        System.out.println("Missing number: " + findMissingNumber(arr)); // Output: 3


    }

    private static int findMissingNumber(int[] arr) {

        int n = arr.length+1;
         int expectedsum = n * (n+1) /2;
         int actualSum =0;

         for (int num : arr){
             actualSum += num;
         }

         return expectedsum - actualSum;
    }
}

//expectedSum=n(n+1)/2

//missing=expectedSum−actualSum

