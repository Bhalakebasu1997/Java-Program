package DSA.SearchingCounting;

//Find the index of the first occurrence of a given number.
//Time Complexity:
//O(n) → In the worst case, we may have to scan the entire array.
//
//Space Complexity:
//O(1) → No extra space used, only a few integer variables.
//


import java.util.stream.IntStream;

public class FirstOccurrenceStream {

    public static void main(String[] args) {

        int[] arr = {4, 2, 3, 2, 5, 1, 2};
        int target = 2;
        int index = findFirstOccurrence(arr, target);


        System.out.println(index);
    }

    private static int findFirstOccurrence(int[] arr, int target) {
        for (int i = 0; i <arr.length; i++) {
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }
//            IntStream.range(0, arr.length).filter(i->arr[i] == target).findFirst().orElse(-1);

}
