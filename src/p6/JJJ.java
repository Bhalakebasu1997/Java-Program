package p6;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class JJJ {
    private static Object Integer;

    public static void main(String[] args) {

        Integer[] array1 = {3, 1, 5};
        Integer[] array2 = {2, 4, 6};
//        List<Integer> mergedList = Stream.concat(Arrays.stream(array1), Arrays.stream(array2))
//                .collect(Collectors.toList());
//
//        mergedList.sort(Integer::compareTo);

       // Integer[] mergedArray = mergedList.toArray(new Integer[0]);

    //    System.out.println(Arrays.toString(mergedArray));


       List<Object> collect = Stream.of(array1, array2).flatMap(Arrays::stream).distinct().sorted().collect(Collectors.toList());


        System.out.println(collect);

        String s1 = "java is better than apple";
        int i = s1.lastIndexOf('a');
        System.out.println(i);
        int ya = s1.lastIndexOf('a', i - 2);
        int a = s1.lastIndexOf('a', ya - 1);

        System.out.println(a);
        System.out.println(ya);


    }
}
