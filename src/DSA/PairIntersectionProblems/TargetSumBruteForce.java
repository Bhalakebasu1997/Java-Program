package DSA.PairIntersectionProblems;

//Find pairs in an array that sum to a given value (Target Sum Problem).

//Find all pairs with a given difference d (|a - b| = d).


// Brute Force Approach (O(N²))
//Time Complexity: O(N²) (nested loops)
//Space Complexity: O(1) (no extra space)


public class TargetSumBruteForce {
    public static void main(String[] args) {

        //  sum to a given value
//        int[] arr = {2, 7, 4, -1, 8, 3};
//        int target = 6;

        int[] arr = {1,5,2,8,3,6};
        int target = 3;
        findPairs(arr, target); // Output: (2, 4) and (-1, 7)

    }

    private static void findPairs(int[] it, int k){
        int n = it.length;
        for(int i=0; i<n; i++){
            for(int j = i+1; j<n; j++){

                //  sum to a given value
//                if(it[i]+it[j] == k){
//                    System.out.println("pairs: ("+ it[i] + ", " + it[j] + ")" );
//                }

                if(Math.abs(it[i]-it[j])== k){
                    System.out.println("Pair (" + it[i] + ", " + it[j]);
                }

            }
        }


    }

}
