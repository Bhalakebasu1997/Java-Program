package DSA.BasicArrayOperations;

//Find the first non-zero element in an array

//Time Complexity:
//O(n) → In the worst case, it scans the entire array.
//
//Space Complexity:
//O(1) → No extra space used.


public class FirstNonZero {

    public static void main(String[] args) {
        int[] arr = {0, 0, 3, 0, 5, 7};

        System.out.println("first non zero" + findfirstZero(arr));

    }

    public static int findfirstZero(int[] arr){

        for(int i =0; i<arr.length; i++){
            if(arr[i]!=0){
                return arr[i];
            }
        }

        return  -1;
    }

}
