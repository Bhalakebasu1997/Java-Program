package DSA.PairIntersectionProblems;

import java.util.HashSet;
//Find pairs in an array that sum to a given value (Target Sum Problem).
//
//Find all pairs with a given difference d (|a - b| = d).


public class TargetSumHashing {
    public static void main(String[] args) {

        int[] arr = {2, 7, 4, -1, 8, 3};
        int target = 6;
        findPairsadd(arr, target);
    }

    private static void findPairsadd(int[] arr, int target) {
        HashSet<Integer> value = new HashSet<>();

        for(int num : arr){
            //sum to a given value
//            int component = target - num;
//            if(value.contains(num)){
//                System.out.println("Pairs: ( " + num + ", " + component + ") " );
//            }


            if(value.contains(num+target)){
                System.out.println("Pairs: ( " + num + ", " + (num+target) + ") " );
            }

            if(value.contains(num-target)){
                System.out.println("Pairs: ( " + num + ", " + (num-target) + ") " );
            }
            value.add(num);
        }
    }
}


//Idea: Store visited elements in a HashSet and check if (target - arr[i]) exists.
//
//Time Complexity: O(N)
//
//Space Complexity: O(N) (due to HashSet)
//
