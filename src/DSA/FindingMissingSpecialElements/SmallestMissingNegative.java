package DSA.FindingMissingSpecialElements;

public class SmallestMissingNegative {

    // Find the smallest missing negative number in an array.

    public static void main(String[] args) {

        int[] arr = {3, -1, -4, 1, -2, -5}; // Missing -3
        System.out.println("Smallest missing negative: " + findSmallestMissingNegative(arr)); // Output: -3


    }

    private static int findSmallestMissingNegative(int[] arr){
        int n = arr.length;

        // Step 1: Place negative numbers in correct index (-1 should be at index 0, -2 at index 1, etc.)
        for (int i = 0; i < n; i++) {
            while (arr[i]< 0 && Math.abs(arr[i]) < n && arr[i] != arr[Math.abs(arr[i])-1]){
                // Swap arr[i] with arr[|arr[i]| - 1]
                int temp = arr[Math.abs(arr[i])-1];
                arr[Math.abs(arr[i])-1] = arr[i];
                arr[i] = temp;
            }
        }
        

        // Step 2: Find the first missing negative number

        for(int i=0; i< n; i++){
            if(arr[i] != -(i+1)){
                return -(i+1);
            }
        }

        // If all negatives from -1 to -n are present, return -(n + 1)

        return -(n+1);
    }

}

//Step 1: Cyclic Sort (Swapping)
//Index	Initial Value	After Swapping (if needed)
//0	3	No change (not negative)
//1	-1	Correct position
//2	-4	Swaps with -2 → [3, -1, -2, 1, -4, -5]
//        3	1	No change
//4	-4	Correct position
//5	-5	Correct position
//Step 2: Find the Missing Negative
//The modified array: [-1, -2, -4, 1, -5, 3]
//
//First index where arr[i] != -(i + 1) is i = 2 (arr[2] = -4 instead of -3).