package p2.inter;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Hashmapshort {

    public static void main(String[] args) {
        Map<String, Integer> hashmap = new HashMap<String, Integer>();
        hashmap.put("David", 23);
        hashmap.put("kamal", 88);
        hashmap.put("Durgesh", 34);
        hashmap.put("Anish", 12);

        System.out.println(hashmap);


      LinkedHashMap<String, Integer> collect = hashmap.entrySet().stream().sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));


//        LinkedHashMap<String, Integer> collect = hashmap.entrySet().stream().sorted(Map.Entry.comparingByKey())
//                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));

//       collect.forEach((key, value)->  System.out.println(key + " "+ value));


        // sort a list of String using java 8
        List<String> list = Arrays.asList("banana", "apple", "cherry", "date", "grape");
        System.out.println(list);
        System.out.println(list.stream().sorted().toList());

        int [] ints = {3,4,5,6,4,5,64,23};
       // List<int[]> va = Arrays.asList(ints);
        List<Integer> vae = Arrays.stream(ints).boxed().sorted((x,y)->x-y).toList();
      //  List<Integer> vae = Arrays.asList(ints).boxed().sorted((x,y)->y-x).toList();
        System.out.println(vae);


        List<Integer> number  = Arrays.asList(1,2,3,4,5,6, 3,2,1,3);
        // double each number of the list using java 8
        List <Integer>  valu =  number.stream().map(e-> e * 2).toList();

         Integer value =  number.stream().mapToInt(e-> e * 2).sum();
        System.out.println(value);

        // find Distinct element from the list using java 8
        System.out.println(number.stream().distinct().toList());

        // Group By Strings of equal length from the list using java 8

        System.out.println("only value start");
        List <String> list3 = Arrays.asList("apple", "banana", "cherray", "date", "graphes", "orange");

        System.out.println(list3.stream().collect(Collectors.groupingBy(String::length)));
        list3.stream().collect(Collectors.groupingBy(String::length));

        // Remove String elements from List where String contains "an" using Java 8
        List<String> an = list3.stream().filter(e -> e.contains("an")).collect(Collectors.toList());
        System.out.println(an);

        List<String> a = list3.stream().filter(e -> e.startsWith("a")).toList();
        System.out.println(a);

        List<String> e1 = list3.stream().filter(e -> e.endsWith("e")).toList();
        System.out.println(e1);

        // join each element from the list of String to form one comma seprated String

        String s  = list3.stream().collect(Collectors.joining(","));
        System.out.println(s);
    }
}
