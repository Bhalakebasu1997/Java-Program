package DSA.BasicArrayOperations;

public class CheckSorted {
    public static boolean isSorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false; // Not sorted
            }
        }
        return true; // Sorted
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5}; // Sorted
        int[] arr2 = {5, 3, 4, 1, 2}; // Not sorted

        System.out.println("Array 1 Sorted? " + isSorted(arr1));
        System.out.println("Array 2 Sorted? " + isSorted(arr2));

    }
}
