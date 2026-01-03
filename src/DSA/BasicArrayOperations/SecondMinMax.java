package DSA.BasicArrayOperations;


//Find the Second Largest and Second Smallest Element (Without Sorting)

//Time Complexity:
//O(n) → We traverse the array once.
//
//Space Complexity:
//O(1) → We use only a few extra variables.




public class SecondMinMax {
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 8, 3, 2, 1, 3};

        int largest = Integer.MIN_VALUE, secondLargest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE, secondsmallest = Integer.MAX_VALUE;

        System.out.println(largest +  "" +  secondLargest + "" + smallest + "" + secondsmallest);

        for(int num : arr){
            if(num>largest ){
                secondLargest = largest;
                largest = num;
            }else if(num > secondLargest  && num != largest){
                secondLargest = num;
            }

            if(num<smallest){
                secondsmallest = smallest;
                smallest = num;
            } else if (num < secondsmallest && num !=smallest) {
                secondsmallest = num;

            }

        }

        System.out.println("secondLargest "+ secondLargest + "secondSmallest " +secondsmallest);
    }
}
