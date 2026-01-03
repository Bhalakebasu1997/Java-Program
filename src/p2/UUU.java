package p2;

import p2.inter.Square;

public class UUU {

    public static void main(String[] args) {

// traditional way to implemen or old type is implement Lambad expression.
//        Square square = new Square() {
//            @Override
//            public void drow(int x) {
//                System.out.println("Output come from drow " + x);
//            }};
//        square.drow(5);

//        Square square1 = (x)-> System.out.println("Drwing from lamdbad ==>" +x);
//        square1.drow(10);

            Square square =  (x)-> {
                int y  = x*x;
                System.out.println("Drwing from lamdbad ==>" +y);
            return y;
            };
        int drow = square.drow(33);

        System.out.println(drow);
            }}

//        Square square = (int x) -> x*x;
//        Integer value = square.calcculate(3);
//        System.out.println(value);