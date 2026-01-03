import java.util.*;

public class Arr {

    public static void main(String [] args){

        Integer [] x= {3,3,2,5,5,6,5,3,7,7,8,5,8,9,5,9};
        //int [] xx = new int[x.length];
        Set<Integer> xx = new HashSet<>();
        for(int i=0; i<x.length; i++){
            for(int j=i+1; j<x.length; j++) {
                if (x[i] == x[j]) {
//                    System.out.print(x[i] + " ");
//                    System.out.println(xx.add(x[i]));
                    xx.add(x[i]);
                }
            }
        }

//        List<Integer> va = Arrays.asList(x);
//        for(Integer in : va){
//
//            xx.add(in);
//
//
//        }
        System.out.println(xx);

    }

}
