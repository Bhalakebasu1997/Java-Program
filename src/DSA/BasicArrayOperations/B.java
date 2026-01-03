package DSA.BasicArrayOperations;

//Find the largest and smallest element in an array.
//Time Complexity:
//O(n) → We traverse the array once.

//Space Complexity:
//O(1) → We use only a few extra variables.


public class B {


    public static void main(String[] args) {
        int it[] = {4, 5, 6, 7, 8, 3, 2, 1, 3};

        int min = it[0], max =it[0];

        for (int i = 0; i < it.length; i++) {
            if(max>it[i]){
                max = it[i];
            }else if(min<it[i]){
                min = it[i];
            }

            System.out.println(max+ "a " +min);

        }

    }
}
