package p3;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatingchar {
    public static void main(String[] args) {
        // first -non-repeating character in a String
        String s = "1 2 4 5 6 7 8 9 4 1 2 1 2 3 2 1";

        // returns a collector implementing a cascaded "group by" operation on input elements of type T,
        // function.identity -> aaccept charcter and return same character
        Map<Character, Long> charcountMap = s.chars().mapToObj(i ->(char) i).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        System.out.println(charcountMap);
        Optional<Character> first= charcountMap.entrySet().stream().filter(characterLongEntry -> characterLongEntry.getValue()==1).map(characterLongEntry -> characterLongEntry.getKey()).findFirst();
        System.out.println(first.orElse(null));
        for (Map.Entry<Character, Long> characterLongEntry : charcountMap.entrySet().stream().filter(e -> e.getValue() >= 1).collect(Collectors.toList())) {

            System.out.println(characterLongEntry);
        }

        charcountMap.entrySet().stream()
                .filter(entry -> entry.getValue() >= 1)
                .forEach(System.out::println);

        //////////////////////////////////////////////////////////////////////////////////////////
//







    }
}
