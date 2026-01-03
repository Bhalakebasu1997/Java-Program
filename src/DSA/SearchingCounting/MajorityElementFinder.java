package DSA.SearchingCounting;

//Find the majority element (appearing more than n/2 times).

public class MajorityElementFinder {

    public static void main(String[] args) {

        int[] arr1 = {3, 3, 4, 2, 3, 3, 3, 2, 3};
        int[] arr2 = {2, 2, 1, 1, 1, 2, 2};

        System.out.println(findMajorityElement(arr1)); // Output: 3
        System.out.println(findMajorityElement(arr2)); // 2


    }

    private static int findMajorityElement(int[] arr1) {
        int candidate =0; int count =0;

       for(int num: arr1){
           if(count==0){
               candidate = num;
           }
           count += (candidate == num) ? 1 : -1;
       }

       for(int num: arr1){
           if(num == candidate){
               count++;
           }
       }
        return (count> arr1.length /2) ? candidate : -1;
    }

}
