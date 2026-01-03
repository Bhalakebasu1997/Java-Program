package trickyquestion;

import java.util.stream.IntStream;

public class firstque {
    public static void main(String[] args) {

//        Integer num1 = 100;
//        Integer num2 =200;

        String num1 = "abc";
        String num2 = "abc";
        String s6 = new String("abc");

        if(num1 == s6){
            System.out.println("both are equals");
        }else{
            System.out.println("Both are not equals");
        }



        // print from 1 to 100 without using any number in java
        int s = 'A'/'A';
        String s1 = "..........";

        for(int i=s; i<=s1.length() * s1.length(); i++){
//            System.out.println(i);
        }

//        for(int i=s; i<= 'd'; i+=1){
//            System.out.println(i);
//        }


        // print 1 to 100 without using  for/while/do-while loop in code

        IntStream.range(1, 21).forEach(e->System.out.println(e));


    }

    public static void printNum(int num){
        if(num<=100){
            System.out.println(num);
            num++;
            printNum(num);
        }
    }

    public static void printNun1(int stnum, int stu){
        if(stnum<=stu){
            System.out.println(stnum);
            stnum++;
            printNun1(stnum, stu);
        }


    }


    // Number of parameter passed . in method
//    maximum number of parameter wee can take for a method in java  ?
//    int, short, byte, boolean, float, classtype --> 254 (non static ) and 255 (static)
//
//    double, long --> 127 (static and non static)
//            2 doubles params --> 4 int params


   // Compare Two Integer Number(Integer caching);
    // -128 to 127




}


