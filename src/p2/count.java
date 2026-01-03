package p2;

import com.sun.tools.javac.Main;

public class count {

    public static void main(String[] args) {
        String s1 = "this is three value ting";
        int countt =1;

        if(s1.charAt(0)==' '){
            countt++;
        }
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) == ' ' && s1.charAt(i + 1) != ' ') {
                countt++;}
        }
        System.out.println(countt);

    }}
