package DSA.BasicArrayOperations;

//Find the sum of even-indexed elements.

//O(n/2) → O(n) → Iterates through half the elements.
//O(1) → Only one extra variable.




public class SumEvenIndex {

    public static void main(String[] args) {

        int[] arr = {4, 5, 6, 7, 8, 3, 2, 1};

        int ie = 0;
        for (int i = 0; i < arr.length; i+=2) {
            ie += arr[i];
        }

        System.out.println(ie);
    }
}
