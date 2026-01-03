package DSA.PairIntersectionProblems;

public class CommanElementsBruteForce {

    public static void main(String[] args) {

        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {3, 4, 5, 6, 7};
        findCommonElements(arr1, arr2);
    }

    private static void findCommonElements(int[] arr1, int[] arr2) {

        System.out.print("Common Elements: ");
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) {
                if (arr1[i] == arr2[j]) {
                    System.out.print(arr1[i] + " ");
                    break; // Avoid duplicates
                }
            }
        }
        System.out.println();

        //  Sorting + Two-Pointer Approach (O(N log N + M log M))
//        Arrays.sort(arr1);
//        Arrays.sort(arr2);
//
//        int i = 0, j = 0;
//        System.out.print("Common Elements: ");
//        while (i < arr1.length && j < arr2.length) {
//            if (arr1[i] < arr2[j]) {
//                i++;
//            } else if (arr1[i] > arr2[j]) {
//                j++;
//            } else { // arr1[i] == arr2[j]
//                System.out.print(arr1[i] + " ");
//                i++;
//                j++;
//            }
//        }
//        System.out.println();


    }
}


//Approach	Time Complexity	Space Complexity	Best for
//Brute Force (O(N × M))	O(N × M)	O(1)	Small arrays
//HashSet (O(N + M)) ✅	O(N + M)	O(N)	Large arrays, fast lookups
//Sorting + Two-Pointers (O(N log N + M log M))	O(N log N + M log M)	O(1)	Sorted arrays or minimal extra space