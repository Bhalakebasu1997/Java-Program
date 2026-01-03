package DSA.SearchingCounting;

//Find the sum of digits of all numbers in an array.

// Time Complexity: O(n * d), where n is the number of elements and d is the number of digits in each number.
//  Space Complexity: O(1), as no extra space is used apart from variables.


public class SumOfDigits {

    public static void main(String[] args) {

        int[] arr1 = {123, 45, 6};  // Expected output: 21
        int[] arr2 = {99, 23, 10};  // Expected output: 24

        System.out.println(sumOfDigitsInArray(arr1));
        System.out.println(sumOfDigitsInArray(arr2));


    }

    private static int sumOfDigitsInArray(int[] arr1) {
        int totalsum =0;

        for(int it: arr1){
          totalsum += singledigit(it);
        }
        return  totalsum;
    }


    private static int singledigit(int num){
            int sum =0;
        while (num>0){
            sum += num%10;
            num /= 10;
        }
        return sum;
    }

}
