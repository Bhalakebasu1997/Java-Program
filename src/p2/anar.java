package p2;

import java.util.Arrays;

public class anar {

    public static void main(String[] args) {

        String s1 ="this";
        String  s2 = "isth";

     //   char c = s1.charAt(1);

        char[] charArray = s1.toCharArray();
        char[] chars = s2.toCharArray();

        Arrays.sort(charArray);
        Arrays.sort(chars);

        boolean equals = Arrays.equals(charArray, chars);
       // Arrays.equals(charArray,chars);
        System.out.println(equals);
    }
}
