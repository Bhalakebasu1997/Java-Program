package p2.inter;

import java.util.Arrays;

public class sing {
//
//    private static  sing value= null;
//    private sing(){
//        System.out.println("I am use only one time");
//    }
//
//    private static sing createvalue() {
//        if (value == null) {
//                value =new sing();
//        }
//        return value;
//    }
//    public static void main(String[] args) {
//        sing createvalue = sing.createvalue();
//        System.out.println(createvalue.hashCode());
//        sing cre = sing.createvalue();
//        System.out.println(cre.hashCode());
//

  //  }


    public static boolean isAnagram(String s1, String s2){

        String s = s1.replaceAll("\\s", "");
        String s3 = s2.replaceAll("\\s", "");

        if(s.length()!=s1.length()){
            return false;
        }else {


        char[] charArray = s1.toLowerCase().toCharArray();
        char[] charArray1 = s2.toLowerCase().toCharArray();
        Arrays.sort(charArray1);
        Arrays.sort(charArray);
        return Arrays.equals(charArray1, charArray);
        }
    }
    public static void main(String[] args) {

        boolean anagram = isAnagram("kishhor", "ksihor");
        System.out.println(anagram);


    }


}
