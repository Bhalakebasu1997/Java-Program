package DSA.SubarrayProblem;

//Find the total count of subarrays with an even sum.


public class EvenSumSubarrays {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(countEvenSumSubarrays(arr)); // Output: 6


    }

    private static int countEvenSumSubarrays(int[] arr){
        int countEven = 1, countOdd =0;
        int prefixsum=0, result =0;

        for (int num : arr){
            prefixsum += num;

            if(prefixsum %2 ==0){
                result += countEven; // Subarrays ending here with even sum
                countEven++;
            }else {
                result += countOdd;   // Subarrays ending here with even sum
                countOdd++;
            }
        }


            return result;
    }
}

//Index	Element	    Prefix  Sum	Parity (Even/Odd)	    Count Even	    Count Odd	Subarrays with Even Sum
//0	                1	    1 (Odd)	Odd	                    1	            1	        0
// 1	            2	     3 (Odd)	Odd	                1	            2	        1 (from countOdd)
//  2	            3	    6 (Even)	Even	            2	            2	        2 (from countEven)
//  3	            4	    10 (Even)	Even	            3	            2	        3 (from countEven)
//  4	            5	    15 (Odd)	Odd	                3	            3	        3 (from countOdd)