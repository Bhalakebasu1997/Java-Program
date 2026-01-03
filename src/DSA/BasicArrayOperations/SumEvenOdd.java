package DSA.BasicArrayOperations;

//Find the Sum of Even and Odd Numbers Separately

//Time Complexity:
//O(n) → Iterates once.
//
//Space Complexity:
//O(1) → Only two extra variables.



public class SumEvenOdd {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6};
            int sumeve = 0; int oddsum = 0;
        for (int it : arr){
            if(it%2 ==0){
                sumeve += it;
            }else {
                oddsum += it;
            }
        }
        System.out.println(sumeve + " " + oddsum);
    }
}
