package DSA.BasicArrayOperations;


//Count the number of positive, negative, and zero elements in an array.

//O(n) → We traverse the array once.

//Space Complexity:
//O(1) → We use only a few extra integer variables.




public class CountElements {

    public static void main(String[] args) {
        int[] arr = {4, -1, 0, 5, -3, 0, 2, -6};

        int positive =0; int negative = 0; int zerovalue =0;

        for(int it: arr){
            if(it>0){
                positive++;
            } else if (it<0) {
                negative++;
            }else {
                zerovalue++;
            }
        }

        System.out.println("positive"+ positive + "negative" + negative + "zero" + zerovalue);


    }
}
