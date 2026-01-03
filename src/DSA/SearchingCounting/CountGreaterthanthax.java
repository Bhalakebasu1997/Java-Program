package DSA.SearchingCounting;

//Count the number of elements greater than X.


//Time Complexity:
//O(n) → Linear scan of the array.
//
//Space Complexity:
//O(1) → No extra space used.



public class CountGreaterthanthax {



    public static void main(String[] args) {

        int[] arr = {1, 4, 7, 3, 9, 2, 10};
        int X = 4;

        int count =0;

        for(int it: arr){
            if(it >4){
                count++;
            }
        }

        System.out.println(count);
    }

}
