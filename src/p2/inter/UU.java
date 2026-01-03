package p2.inter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class UU {
    public static void main(String[] args) {

    //    [12:26 PM] Sakargayen, Ankit
   //     Input : arr[]  = {1, 2, 0, 0, 0, 3, 6}

      //  Output : 1 2 3 6 0 0 0

        String s = "abcabcde";
      //  char[] charArray = s.toCharArray();

        LinkedHashMap<Character, Long> collect = s.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        System.out.println(collect);
        Optional<Map.Entry<Character, Long>> first = collect.entrySet().stream().filter(e -> e.getValue() == 1).findFirst();
        System.out.println(first.orElse(null));
    }
}
