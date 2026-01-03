package DSA.AdvancedOptimizationBasedProblems;

import java.util.ArrayList;
import java.util.List;


// Find the equilibrium index (where the sum of the left part = sum of the right part)
// Find the pivot index (where sum of left & right halves are equal).

//

public class EquilibriumIndex {

    public static void main(String[] args) {

        int[] arr = {-7, 1, 5, 2, -4, 3, 0};

        List<Integer> equilibriumIndexes = findEquilibriumIndexes(arr);

        System.out.println("Equilibrium Indexes: " + (equilibriumIndexes.isEmpty() ? "None" : equilibriumIndexes));

    }

    private static List<Integer> findEquilibriumIndexes(int[] arr) {
        List<Integer> intvalue = new ArrayList<>();
        int totalsum =0; int leffsum =0;

        // compute total sum of Array
        for (int it: arr){
            totalsum += it;
        }

        for (int i =0; i<=arr.length-1; i++){
           if(leffsum ==( totalsum -leffsum -arr[i])){
               intvalue.add(arr[i]);
//               return i; // Found pivot index
           }
           leffsum +=arr[i]; //Update left sum
        }
        return intvalue;
    }
}


//Index i	Left Sum	Right Sum	Condition (leftSum == rightSum)
//0	0	1	❌
//        1	-7	6	❌
//        2	-6	2	❌
//        3	-1	-1	✅ Equilibrium Found
//4	1	-3	❌
//        5	-3	0	❌
//        6	0	0	✅ Equilibrium Found
//✅ Equilibrium Indexes: [3, 6]
//
