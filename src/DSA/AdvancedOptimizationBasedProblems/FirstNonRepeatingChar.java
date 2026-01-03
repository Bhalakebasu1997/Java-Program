package DSA.AdvancedOptimizationBasedProblems;


import java.util.LinkedHashMap;
import java.util.Map;

// Find the first non-repeating character in a string
public class FirstNonRepeatingChar {

    public static void main(String[] args) {
        String s = "swiss";

      char firstNonrepeating =   findFirstNonRepeatingarray(s);

    }

    private static char findFirstNonRepeatingarray(String s) {
        Map<Character, Integer> mmap = new LinkedHashMap<>();

        for (char ch : s.toCharArray()){
            mmap.put(ch, mmap.getOrDefault(ch, 0)+1);
        }

        for (char ch: s.toCharArray()){
            if(mmap.get(ch)==1){
                return ch;
            }
        }
        return '\0';
    }

}
