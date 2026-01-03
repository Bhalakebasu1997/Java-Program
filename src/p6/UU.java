package p6;


import java.util.Arrays;

public class UU {

    public static void main(String[] args) {
        String s1 = "hello";


        char c ;
      //  char c = '\0';
        for(int i=0; i<s1.length(); i++){
             c = s1.charAt(i);

        }

        System.out.println();


//        StringBuffer stringBuffer = new StringBuffer();
//        for(int i=s1.length()-1; i>=0; i--){
//            char c1 = s1.charAt(i);
//            stringBuffer.append(s1.charAt(i));
//         //   System.out.print(c1);
//        }
//
//        System.out.println(stringBuffer);
        char [] ch =  s1.toCharArray();

       // char c ;
//        for(int i=0; i< ch.length; i++){
//            c = ch[i];
//            System.out.println(c);
//        }

//        for(char c1 : ch){
//            System.out.print(c1);
//        }

//        for(int i= ch.length-1; i>=0; i--){
//            c = ch[i];
//            System.out.print(c);
//        }

        String s5 = "java is best     code";
        String []  s6 = s5.split("\\s+");
        for(int i=s6.length-1; i>=0; i--){
            String s = s6[i];
        //    System.out.print(s.trim()+ " ");
        }

//        System.out.println(Arrays.toString(ch));

    }
}
