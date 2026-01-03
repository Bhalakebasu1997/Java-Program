package p2;

import com.sun.source.doctree.SeeTree;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class java8 {

    public static void main(String[] args) {
        int[] it = {1, 2, 3, 4, 5};

        // Convert int array to List<Integer>
      //  List<Integer> list = Arrays.asList(array);
      //  it returns a fixed-size list backed by the array. cannot add or remove elements from the list,
        // boxed() method to convert them to Integer objects
      //  Arrays.stream() method to create a stream of int values,

        List<Integer> list = Arrays.stream(it).boxed().toList();
        System.out.println(list);

                String string = Arrays.toString(it);
        System.out.println(string);


        List<Integer> list1 = Arrays.asList(1, 3, 4, 5, 7, 8);
       List<Integer> list2 = Arrays.asList(4,1,3,4,5,6,7,8,9,11,13,14,16);

        Set<Integer> collect = Stream.concat(list1.stream(), list2.stream()).collect(Collectors.toSet());

        Integer integer = collect.stream().max((x1, x2) -> x1 - x2).get();
        System.out.println("max"+integer);
        System.out.println(collect);


        Integer integer1 = collect.stream().min((x, y) -> x - y).get();
        System.out.println(integer1);

        List<Integer> collect1 = collect.stream().sorted(Comparator.comparingInt(Integer::intValue).reversed()).collect(Collectors.toList());
        System.out.println(collect1);

        System.out.println(5/2); // 2
        System.out.println(5.0/2.0); // 2.5

        int [] arr = new int[5];
        int length = arr.length;
        System.out.println(arr[length-1]); // ArrayIndexOutOfBoundException

        try{
            System.out.println("In try print");
            System.exit(0); // programming will terminate by jvm
        }catch (Exception e){
            System.out.println("In catch print");
        }finally {
          //  System.exit(0); // programming will terminate by jvm
            System.out.println("in final output");

        }




    }
}
