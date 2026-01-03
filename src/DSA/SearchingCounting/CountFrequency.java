package DSA.SearchingCounting;

import java.util.HashMap;
import java.util.Map;

//Count the frequency of each element in an array.


public class CountFrequency {

    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 8, 3, 2, 1, 3, 6, 4, 7, 2, 3};
        countFrequency(arr);

        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num: arr){
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0)+1);
        }

       for(Map.Entry<Integer, Integer> entry: frequencyMap.entrySet()){
           System.out.println("Element: " + entry.getKey() + " → Frequency: " + entry.getValue());
       }

//        Map<Integer, Long> frequencyMap = Arrays.stream(arr)
//                .boxed()
//                .collect(Collectors.groupingBy(e -> e, Collectors.counting()));
//
//        frequencyMap.forEach((key, value) -> System.out.println("Element: " + key + " → Frequency: " + value));


    }

    private static void countFrequency(int[] arr) {

    }

}
