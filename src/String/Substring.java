package String;


import java.util.HashMap;
import java.util.Map;

public class Substring {


    public static int create(String s) {
        int logestSubstringlength = 0;
        String logestSubstring = null;

        String s1 = s.trim().replaceAll(" ", "");
        Map<Character, Integer> map = new HashMap<>();
        char[] arr = s1.toCharArray();


        for (int i = 0; i < s1.length(); i++) {
            //   char ch = s.charAt(i);


            char ch = arr[i];

            if (!map.containsKey(ch)) {
                map.put(ch, i);
            } else {
                i = map.get(ch);
                map.clear();
            }

            if (map.size() > logestSubstringlength) {
                logestSubstringlength = map.size();
                logestSubstring = map.keySet().toString();

            }

        }

        System.out.println(logestSubstring);

        return logestSubstringlength;

    }

    public static void main(String[] args) {

        Substring.create("java is not coding ");

    }


}
