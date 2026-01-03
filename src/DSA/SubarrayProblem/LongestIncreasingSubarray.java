package DSA.SubarrayProblem;

//Find the longest contiguous increasing subarray.

public class LongestIncreasingSubarray {

    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 4, 7};
        System.out.println("Longest Contiguous Increasing Subarray Length: " + findLongestIncreasingSubarray(arr));

    }

    private static int findLongestIncreasingSubarray(int[] arr) {
    if(arr== null && arr.length ==0) return  0;

    int maxlength =1;
    int currentlength =1;

        for (int i = 1; i < arr.length; i++) {
        if(arr[i]>arr[i-1]){
            currentlength++;
            maxlength = Math.max(maxlength, currentlength);
        }else {
            currentlength =1;
        }

        }

        return maxlength;

    }
}
