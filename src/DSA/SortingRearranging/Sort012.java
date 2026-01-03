package DSA.SortingRearranging;

import java.util.Arrays;

// Sort an array of {0s, 1s, 2s} (Dutch National Flag Algorithm).


public class Sort012 {

    public static void main(String[] args) {

        int[] arr = {2, 0, 2, 1, 1, 0};

        sortColors(arr);

        System.out.println(Arrays.toString(arr)); // Output: [0, 0, 1, 1, 2, 2]

    }

    private static void sortColors(int[] arr) {

        int l =0, m = 0, h=arr.length-1;

        while (m<=h){
            if(arr[m] == 0){
                swapint(arr, l,m);
                l++;
                m++;
            } else if (arr[m]==1) {
                m++;
            }else {
                swapint(arr, m, h);
                h--;
            }
        }
    }

    private static void swapint(int[] arr, int a, int b) {
        int tem = arr[a];
        arr[a] = arr[b];
        arr[b] = tem;

    }


}

//Step	l	m	h	Array Transformation
//1	0	0	5	{2, 0, 2, 1, 1, 0} → Swap 2 ↔ 0
//        2	0	0	4	{0, 0, 2, 1, 1, 2} → l++, m++
//        3	1	1	4	{0, 0, 2, 1, 1, 2} → m++
//        4	1	2	4	{0, 0, 1, 2, 1, 2} → Swap 2 ↔ 1
//        5	1	2	3	{0, 0, 1, 1, 2, 2} → m++
//Final Output: {0, 0, 1, 1, 2, 2}
