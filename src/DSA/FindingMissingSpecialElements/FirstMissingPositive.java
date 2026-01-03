package DSA.FindingMissingSpecialElements;


// Find the first missing positive integer from an unsorted array.


public class FirstMissingPositive {

    public static void main(String[] args) {


        int[] arr = {3, 4, -1, 1};
        System.out.println(findFirstMissingPositive(arr)); // Output: 2


    }


    private static int findFirstMissingPositive(int[] it){
        int n = it.length;

        // Place each number in its correct position
        for (int i = 0; i < n; i++) {
            while (it[i]>0 && it[i] <=n && it[i] != it[it[i]-1]){
                int temp = it[it[i]-1];
                it[it[i]-1] = it[i];
                it[i] = temp;
            }
        }


        // Identify the first missing positive integer
        for (int i = 0; i < n; i++) {
            if(it[i] != i+1){
                return i+1;
            }
        }
        // If all numbers from 1 to N are present,, return N+1;
        return n+1;
    }
}
