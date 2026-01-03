package DSA.SortingRearranging;

//Positive and negative numbers are placed alternatively.

//✅ Time Complexity: O(n), since each element is checked at most once.
//        ✅ Space Complexity: O(1), as the rearrangement is done in-place.



import java.lang.reflect.Array;
import java.util.Arrays;

public class PositiveNegativeNum {

    public static void main(String[] args) {
        int[] arr = {3, -2, 1, -5, 6, -4, -7, 8};
        rearrangeAlternating(arr);
        System.out.println(Arrays.toString(arr));

    }

    private static void rearrangeAlternating(int[] arr) {
        int positiveNum=0; int negativeNum =1;
        int n = arr.length;

        while (positiveNum < n && negativeNum <n){
            // Check if the positive index has a positive number
            if(arr[positiveNum]>=0){
                positiveNum +=2;
            }

            // Check if the negative index has a negative number
            else if (arr[negativeNum]<0) {
                negativeNum +=2;
            }else {
                int temp = arr[positiveNum];
                arr[positiveNum] = arr[negativeNum];
                arr[negativeNum] = temp;
                positiveNum++;
                negativeNum++;
            }
        }

    }
}
