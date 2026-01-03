package DSA.BasicArrayOperations;

import java.lang.reflect.Array;
import java.util.Arrays;

public class RemoveDuplicatesSorted {

    public static void main(String[] args) {
        int[] arr = {4, 2, 3, 2, 4, 1, 5, 3};
        int newLength = removeDuplicates(arr);

        for(int i=0; i<newLength; i++){
            System.out.println(arr[i]);
        }


    }

    public static int removeDuplicates(int[] arr){
        if(arr.length ==0 ) return  0;

        Arrays.sort(arr);
        int index =0;

        for(int i=1 ; i<arr.length; i++){
            if(arr[i]!= arr[index]){
                index++;
                arr[index ] = arr[i];
            }
        }
        return index+1;

    }
}
