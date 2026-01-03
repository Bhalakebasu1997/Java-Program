package DSA.PairIntersectionProblems;

import sineriobasedques.I;

import java.util.HashSet;

public class ArrayIntersection {

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5, 6};
        int[] arr2 = {4, 5, 6, 7, 8};
        findIntersection(arr1, arr2);
    }

    private static void findIntersection(int[] arr1, int[] arr2) {
        HashSet<Integer> hashSet = new HashSet<>();
        HashSet<Integer> insertSet = new HashSet<>();

        for (int it : hashSet){
            hashSet.add(it);
        }
        for(int it1: insertSet){
            if(hashSet.contains(it1)){
                insertSet.add(it1);
            }
        }
        System.out.println("Insertion" + insertSet);
    }
}

//Time Complexity: O(N + M)
//Space Complexity: O(N) (due to HashSet storage)


