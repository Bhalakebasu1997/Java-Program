package p2;

import java.util.Arrays;

public class coutnchar {
    public static void main(String[] args) {


        String s = "this is my car";
       char [] chars = s.toCharArray();
       System.out.println("values"+ chars.length);
        for(int i=0; i<chars.length; i++){

            String s2 ="";
            System.out.println(s2);
            while(i<chars.length && chars[i]!=' '){
//                System.out.println(i +" "+chars[i]);
                s2 =s2+chars[i];
                i++;
            }
            if(s2.length()>0){
                System.out.println(s2 +""+ s2.length());
            }
        }

//        Map<String, Integer>  value=  Arrays.Stream(li.split("\\s+")
//                .collecct(Collectors.toMap(Function.identity(), String::length));
//
//        value.forEach((word, lengtht)->System.out.println(word, + "" + legnth));


    }
}
