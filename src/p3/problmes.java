package p3;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class problmes {
    public static void main(String[] args) {

        String s = "Welcome to crackit youtube channel." +
                "crackit youtube channel helps to understand the concepts clear for your interview.";
        /*
        Find Duplicate words in a String
        Count the occurrences of each word in a String
        count the occurrences of duplicate words in a string
         */
        //# Find Duplicate words in a string
        // steps :
        /*
        Convert this String lowerCase
        Convert String to Array of words
        Identify the words that are duplicates
        Set-> not allow only distinct elements
         */
        List<String> wordlist = Arrays.stream(s.toLowerCase().split(" ")).collect(Collectors.toList());
        HashSet hashSet = new HashSet();
        // If I want to dublicate element
        List<String> collect1 = wordlist.stream().filter(e -> !hashSet.add(e)).collect(Collectors.toList());
        System.out.println(collect1);
        // If I want to unique elements, and  if you want to not dublicate elements
//        List<String> collect1 = wordlist.stream().filter(e -> hashSet.add(e)).collect(Collectors.toList());
//        System.out.println(collect1);
    //    Count the occurrences of each word in a String or Number of words counts
     /*
        Convert this String lowerCase
        Convert String to Array of words
      map -> (k->word, v-> no.of times)
         */

        // we need to provide keymapper -> mapping function to produce the key
        // , valueMapper, -> mapping function to produce the value
        // mergeFunction -> a merge function, used to resolve collisions between the value.
        // Function.identity()--> function that always return its input argument
        Map<String, Integer> collect = wordlist.stream().collect(Collectors.toMap(
                Function.identity(),
                w -> 1,
                Math::addExact
        ));
        System.out.println(collect);

        // Find duplicate occurences only
        Map<String, Integer> collect2 = collect.entrySet().stream().filter(se -> se.getValue() == 1).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        System.out.println(collect2);

    }
}

/*
Note:
Merge Function :
suppose collisions In our case
one laptop,
laptop already present , I am tryping to put laptop again in map , It should be apply mergeFunction
 */