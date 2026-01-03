package p2.inter;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class maiin {
   public static void main(String[] args) {
//
       int[] arr = {1, 2, 0, 0, 0, 3, 6};
/////        rearrangeArray(arr);
//        System.out.println(Arrays.toString(arr));
//    }
//
//    //
//    public static void rearrangeArray(int[] arr) {
//       Arrays.sort(arr, Comparator.comparingInt(i -> i == 0 ? Integer.MAX_VALUE : i));
////                    }
//
//    }

       // reverse Order
       List<Integer> llist = Arrays.stream(arr).boxed().sorted(Comparator.comparingInt(Integer::intValue).reversed()).toList();
       System.out.println(llist);

       // assending Order
       List<Integer> li = Arrays.stream(arr).boxed().sorted().toList();
       System.out.println(li);

       List<Integer> lit = Arrays.asList(1,2,8,6,3,4,5).stream().sorted().toList();

     //  List <Integer> list = lit.stream().sorted().toList();
       System.out.println(lit);

       Integer lit2 = Arrays.asList(1,2,8,6,3,4,5).stream().min((x,y)-> x-y).get();
       Integer lit3 = Arrays.asList(1,2,4,5,6,7).stream().max(Comparator.comparingInt(Integer::intValue)).get();
     //  System.out.println(lit3);

       List<Integer> va = Arrays.asList(1,24,55,334,2345).stream().sorted(Comparator.comparingInt(Integer::intValue).reversed()).toList();
       System.out.println(va);

      long log =  Arrays.asList(1,2,8,6,3,4,5).stream().count();

      // System.out.println(log);
   }

}