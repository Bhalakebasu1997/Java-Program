package DSA.AdvancedOptimizationBasedProblems;

import java.util.*;
// Find the first repeating and first non-repeating element in an array.

public class FirstRepeatingNonRepeating {

    public static void main(String[] args) {

        int[] arr = {10, 5, 3, 4, 3, 5, 6};

        int firstRepeating = findFirstRepeating(arr);
        int firstNonRepeating = findFirstNonRepeating(arr);

        System.out.println("First Repeating Element: " + (firstRepeating != -1 ? firstRepeating : "None"));
        System.out.println("First Non-Repeating Element: " + (firstNonRepeating != -1 ? firstNonRepeating : "None"));

    }

    private static int findFirstRepeating(int[] arr) {
        Set<Integer> seen = new HashSet<>();
        int firstrepeating = -1;

        for (int i = arr.length-1; i>=0; i--) {
            if(seen.contains(arr[i])){
                firstrepeating = arr[i];
            }else {
                seen.add(arr[i]);
            }
        }
        return firstrepeating;
    }

    private static int findFirstNonRepeating(int[] arr) {
        int firstRepeating = -1;
        Map<Integer, Integer> map = new LinkedHashMap<>();


        for (int it: arr){
            map.put(it, map.getOrDefault(it, 0)+1);
        }

        for (int num: arr){
            if(map.get(num)==1){
                return num;
            }
        }
        return firstRepeating;
    }
}
