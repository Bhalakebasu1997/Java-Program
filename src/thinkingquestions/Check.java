package thinkingquestions;

public class Check {

    Check(){
        System.out.println("Test completed");
    }

    public static double get(){
        System.out.println("I have print ");
        // no error and no output because method called by object in main method but in the program no object creation and
        // also not called the method
        return 4;


    }

    public static void main(String[] args) {

        // 1)
//        try{
//            System.out.println("c");
//            return;
//        }finally {
//            System.out.println("p");
//        }
//        System.out.println("i");
         // output ==> Unreachable error or Unreachable error last one


       // 2)
        new Check();

        // 3
        int [] a = {1,2,3,4};
        for(float f : a){
            System.out.print(f);
            System.out.print(" ");
            // int can be implicity converted into flote by jvm
        }


        int min = Math.min(2, 4);
        int max = Math.max(3, 5);
        System.out.println(min);
        System.out.println(max);


    }
}


// Note : The time complexitiy of the giveen code is O(n), where 'n' is the value of the variable n.
// this is because of the loop iterates 'n' times and each iterate has constant time complexity.

