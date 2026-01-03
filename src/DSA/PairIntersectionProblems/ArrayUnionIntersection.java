package DSA.PairIntersectionProblems;

import java.util.Arrays;

public class ArrayUnionIntersection {

    public static void main(String[] args) {

        int[] arr1 = {1, 2, 3, 4, 5, 6};
        int[] arr2 = {4, 5, 6, 7, 8};
        findUnionAndInterSection(arr1, arr2);
    }

    private static void findUnionAndInterSection(int [] arr1,  int[] arr2){
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        int i = 0, j = 0;
        System.out.print("Union: ");
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j]) {
                System.out.print(arr1[i++] + " ");
            } else if (arr1[i] > arr2[j]) {
                System.out.print(arr2[j++] + " ");
            } else {
                System.out.print(arr1[i] + " "); // Common element (union)
                i++;
                j++;
            }
        }

        while (i < arr1.length) System.out.print(arr1[i++] + " ");
        while (j < arr2.length) System.out.print(arr2[j++] + " ");

        i = 0; j = 0;
        System.out.print("\nIntersection: ");
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j]) {
                i++;
            } else if (arr1[i] > arr2[j]) {
                j++;
            } else {
                System.out.print(arr1[i] + " "); // Common element (intersection)
                i++;
                j++;
            }
        }
    }
}

//Approach	Time Complexity	Space Complexity	Best For
//Brute Force (Nested Loops)	O(N × M)	O(1)	Small arrays
//HashSet (O(N + M))	O(N + M)	O(N + M)	Large arrays, quick lookup
//Two Pointer (Sorted Arrays)	O(N log N + M log M)	O(1)	Sorted arrays or when modifying is allowed