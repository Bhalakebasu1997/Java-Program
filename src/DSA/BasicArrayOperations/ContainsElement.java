package DSA.BasicArrayOperations;

public class ContainsElement {

    public static void main(String[] args) {

        int[] arr = {4, 5, 6, 7, 3};

        int target = 3;

        System.out.println(containsElement(arr, target));
    }

//     return Arrays.binarySearch(arr, target) >= 0;

    public static boolean containsElement(int[] arr, int target) {
        for (int num : arr) {
            if(num == target){
                return true;
            }
        }
        return false;
    }
}
