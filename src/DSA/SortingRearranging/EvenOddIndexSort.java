package DSA.SortingRearranging;

//Even index has even numbers, and odd index has odd numbers.

// Time Complexity: O(n), since each element is checked at most once.
// Space Complexity: O(1), since no extra space is used.


import java.util.Arrays;

public class EvenOddIndexSort {

    public static void main(String[] args) {

        int[] arr = {3, 1, 2, 4, 5, 6, 7, 8};

        rearrangeEvenOddIndices(arr);
        System.out.println(Arrays.toString(arr));

    }

    private static void rearrangeEvenOddIndices(int[] arr) {
        int evenIndex=0; int oddIndex =1;
        int n = arr.length;

        while (evenIndex<n && oddIndex<n){

            if(arr[evenIndex]%2==0){
                evenIndex +=2;
            } else if (arr[oddIndex]%2==1) {
                oddIndex +=2;
            }else {
               int tem =  arr[evenIndex];
               arr[evenIndex] = arr[oddIndex];
               arr[oddIndex] = tem;
               evenIndex +=2;
               oddIndex +=2;
            }


        }



    }

}
