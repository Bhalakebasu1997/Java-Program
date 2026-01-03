package p6;

import java.util.Arrays;

public class TT {

    public static void main(String[] args) {
        String s = "welcome to the interview";
        //Output: "interview the to welcome"

       // String s = "  accolite digital  ";
      //  Output: "digital accolite"

       // String s = "mercury     venus earth";
      //  Output: "earth venus mercury"



        StringBuffer stringBuffer = new StringBuffer();
        String[] s1 = s.trim().split( "\\s+");
        for (int i = s1.length-1; i>=0; i--) {
            stringBuffer.append(s1[i].trim()+ " ");
        }

        System.out.println(stringBuffer);


      //  System.out.println(Arrays.stream(s1).toList());

        String s6 = null;
        System.out.println(String.valueOf(s6));

        String s7 = null;
        System.out.println(s7.toString());

//        System.out.println(s7.toString());



    }
}
