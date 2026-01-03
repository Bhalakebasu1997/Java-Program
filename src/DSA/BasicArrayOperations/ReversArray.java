package DSA.BasicArrayOperations;

//Reverse an array without using extra space.

//O(n) → Each element is swapped once.
//
//Space Complexity:
//O(1) → No extra space is used; swaps occur in-place.




public class ReversArray {

    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 8};

        int left =0; int right =arr.length-1;

            while (left<right){
                int tem = arr[left];
                arr[left] = arr[right];
                arr[right] = tem;
                left++;
                right--;

        }

            for(int it : arr){
                System.out.println(it);
            }
        System.out.println();
    }
}

//List<Integer> list = Arrays.asList(arr);
//        Collections.reverse(list);
