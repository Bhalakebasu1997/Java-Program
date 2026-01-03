package DSA.AdvancedOptimizationBasedProblems;

//Find the next greater element for each element in an array.
public class NextGreaterElement {

    public static void main(String[] args) {

        int[] arr = {4, 5, 2, 10, 8};
        int[] nge = findNextGreaterElement(arr);

        System.out.print("Next Greater Elements: ");
        for (int num : nge) {
            System.out.print(num + " ");
        }
    }

    private static int[] findNextGreaterElement(int[] arr) {
        int n = arr.length;
        int [] result = new int[n];

        for (int i = 0; i < n; i++) {
        result[i] = -1;
            for (int j = i+1; j < n; j++) {
                if(arr[j]>arr[i]){
                    result[i] = arr[i];
                    break;
                }
            }
        }
        return result;
    }
}
