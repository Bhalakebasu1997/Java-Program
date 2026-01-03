package DSA.SearchingCounting;

import java.util.HashMap;
import java.util.Map;



public class MostFrequentElement {

//    Find the most frequent element in an array.

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 2, 2, 5, 6, 2};
        System.out.println("Most frequent element: " + findMostFrequent(arr));


    }

    private static int findMostFrequent(int[] arr) {

        Map<Integer, Integer> ma =  new HashMap<>();
        int maxcount =0, mostfrequ = arr[0];

        for(int it: arr){
            ma.put(it, ma.getOrDefault(it, 0)+1);
            if(ma.get(it)>maxcount){
                maxcount = ma.get(it);
                mostfrequ = it;
            }
        }

        return mostfrequ;

    }
    
    
}
