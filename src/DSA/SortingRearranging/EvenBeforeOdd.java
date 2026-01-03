package DSA.SortingRearranging;

import java.util.Arrays;

//All even numbers appear before odd numbers.
//Time Complexity: O(n), since each element is checked at most once.
// Space Complexity: O(1), since the sorting is done in place.



public class EvenBeforeOdd {

    public static void main(String[] args) {

        int[] arr = {3, 1, 2, 4, 7, 6, 9, 8};
        rearrangeEvenOdd(arr);
        System.out.println(Arrays.toString(arr));
        // Example Output: [8, 6, 2, 4, 7, 3, 9, 1] (All evens before odds)


    }

    private static void rearrangeEvenOdd(int[] arr) {

        int left =0; int right = arr.length-1;

        while (left<right){

            while (left<right && arr[left]%2 ==0){
                left++;
            }

            while (left<right && arr[right]%2 ==1){
                right--;
            }

            if(left<right){
                swapvalue(arr, left, right);
                left++;
                right--;
            }

        }


    }

    private static void swapvalue(int[] arr, int left, int right) {
        int temp = arr [left];
        arr[left] = arr[right];
        arr[right] =temp;
    }


}
