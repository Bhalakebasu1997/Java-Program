package DSA.SearchingCounting;

//Find the sum of digits of all numbers in an array.

public class SingleElementFinder {

    public static void main(String[] args) {

        int[] arr1 = {4, 1, 2, 1, 2};  // Expected output: 4
        int[] arr2 = {7, 3, 5, 3, 5};  // Expected output: 7

        System.out.println(findSingleElement(arr1));
        System.out.println(findSingleElement(arr2));

    }

    private static int findSingleElement(int[] arr1) {
        int result =0;
        for (int num: arr1){
            result ^=num;
        }
        return result;
    }
}

//4 ^ 1 ^ 2 ^ 1 ^ 2
//        = (4 ^ (1 ^ 1) ^ (2 ^ 2))
//        = (4 ^ 0 ^ 0)
//        = 4
