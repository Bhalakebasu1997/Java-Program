package DSA.SearchingCounting;

//Find the index of the last occurrence of a given number.

public class lastOccuranceIndex {

    public static int findLastOccurrence(int[] arr, int target) {
        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] == target) {
                return i; // Last occurrence found
            }
        }
        return -1; // Not found
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 3, 2, 5, 1, 2};
        int target = 2;
        int index = findLastOccurrence(arr, target);

        System.out.println("Last occurrence of " + target + " is at index: " + index);

    }
}