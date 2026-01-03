package DSA.AdvancedOptimizationBasedProblems;

public class XOROfArray {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("XOR of all elements: " + findXOR(arr));

    }

    private static int findXOR(int[] arr) {
        int xorResult =0;
        for(int num: arr){
            xorResult ^=num;
        }

        return xorResult;
    }

}

//XOR = 1 ^ 2 ^ 3 ^ 4 ^ 5
//        = (1 ^ 2) ^ 3 ^ 4 ^ 5  → 3
//        = 3 ^ 3 ^ 4 ^ 5       → 0
//        = 0 ^ 4 ^ 5           → 4
//        = 4 ^ 5               → 1
//Final Result: 1