package p2.inter;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class My {
    public static void main(String[] args) {

        //Input: {1,34,56,2,42,59}

        int [] list = {1,34,56,2,42,59};

        Integer integer = Arrays.stream(list).boxed().sorted((x, y) -> y-x).skip(1).findFirst().orElseThrow(null);
        Integer integer1 = Arrays.stream(list).boxed().sorted(Comparator.comparingInt(Integer::intValue).reversed()).skip(3).findFirst().get();
        System.out.println(integer1);
        System.out.println(integer);
//        //  List<int[]> list1 = Arrays.asList(list);
//        List<Integer> collect = Arrays.stream(list).boxed().sorted(Comparator.comparingInt(Integer::intValue).reversed()).toList();
////                .reversed()).collect(Collectors.toList());
//        System.out.println(collect);
//
//         Integer inva = Arrays.stream(list).boxed().sorted(Comparator.comparingInt(Integer::intValue).reversed()).skip(1).findFirst().orElseThrow(null);
//        System.out.println(inva);
//
//        // find sum of squares of even number
//        System.out.println(collect.stream().filter(e->e %2==0).mapToInt(e->e * e).sum());
//        System.out.println(collect.get(3));

//        List<Integer> collect = list.stream()
//                .sorted(Comparator.reverseOrder())
//                .collect(Collectors.toList());

    //    System.out.println();



    }
}
