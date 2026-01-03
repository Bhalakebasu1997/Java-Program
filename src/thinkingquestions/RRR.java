package thinkingquestions;

import java.util.stream.IntStream;

public class RRR {

    public static void main(String[] args) {
//            int i =0;
//            int j=i;
//            j = i-- + --j;
//        System.out.println(i + "&& " + j);
     //   RRR.main(3);

        System.out.println("One");


    int x=10;
        System.out.println(x++);
        System.out.println(--x);
        System.out.println(x--);
        System.out.println(x);


//        int valu = 'A'/'A';
//        String s = ".........";
//        for(valu ; valu < ((s * 10)); i++){
//            System.out.println(i);
//        }

     //   IntStream.range(0, 101).forEach(value -> System.out.println(value));

        String  e = new String("xyz"); // stack, scp
        String  y = "abc"; // scP
        e = e +y ;
        System.out.println(e);  // four Object create.


        //3)
  //  RRR t = new RRR();
    RRR t = null;
    boolean r = t instanceof RRR ;
        System.out.println(r);
    }

    public static void main(Integer ...args) {

        System.out.println("I am Integer");




        // Exception
    }








}
