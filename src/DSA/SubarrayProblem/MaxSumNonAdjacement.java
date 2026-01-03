package DSA.SubarrayProblem;

//Find the maximum sum of non-adjacent elements in an array.


//constant space and linear time complexity



public class MaxSumNonAdjacement {

    public static void main(String[] args) {

        int[] arr = {3, 2, 5, 10, 7};
        System.out.println("Maximum Sum of Non-Adjacent Elements: " + maxSumNonAdjacent(arr));

    }

    private static int maxSumNonAdjacent(int[] arr){

        if(arr == null || arr.length == 0 ) return 0;
        if(arr.length ==1) return arr[0];

        int include = arr[0];
        int exclude =0;

        for (int i = 0; i < arr.length; i++) {
            int newInclude = exclude + arr[i];
            int newExclude = Math.max(include, exclude);

            include = newInclude;
            exclude = newExclude;

        }
        return Math.max(include, exclude);
    }
}
