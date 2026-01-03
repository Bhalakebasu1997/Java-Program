package DSA.BasicArrayOperations;


//Find the sum and product of all elements in an array.

//Time Complexity:
//O(n) → Single pass through the array.
//
//Space Complexity:
//O(1) → Only two extra variables.


public class SumProductArray {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int su = 0; int pr = 1;
        for(int it : arr){
            su += it;
            pr *= it;
            }
        System.out.println("sum " + su + "product " + pr);
    }
}
