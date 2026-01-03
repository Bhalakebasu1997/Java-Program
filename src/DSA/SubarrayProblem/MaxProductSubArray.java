package DSA.SubarrayProblem;

// Find the subarray with the maximum product.



public class MaxProductSubArray {


    public static void main(String[] args) {
        int[] arr = {2, 3, -2, 4};  // Example input
        System.out.println("Maximum Product Subarray: " + maxProduct(arr));


    }

    private static int maxProduct(int [] num){

        if(num == null && num.length ==0 ){
            return 0;
        }

        int maxproduct = num[0];
        int minproduct = num[0];
        int globalmax = num[0];

        for (int i = 1; i < num.length; i++) {
            int nums =  num[i];

            // swap
            if(nums <0){
                int temp = maxproduct;
                maxproduct = minproduct;
                minproduct = temp;
            }

            maxproduct = Math.max(nums, maxproduct * nums);
            minproduct = Math.min(nums, minproduct * nums);

            globalmax = Math.max(globalmax, maxproduct);



        }
        return globalmax;

    }
}
