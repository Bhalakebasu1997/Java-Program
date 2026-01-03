//class A{
//    void m1() throws ArrayIndexOutOfBoundsException{
//        System.out.println("in m1 A");
//    }
//}

//Class B extends A {
//    void m1() throws IndexOutOfBoundsException{
//
//        System.out.println("In m1 B");
//    }
//}


public class Exce {

    public static void main(String[] args) {

    }

}

//whether it's checked or unchecked.....
// if parent class is throwing any unchecked exception then it's subclass either cannot throw any exception....
// but if child class is throwing any exception then it must be either child class of parent unchecked exception ....
// or any new unchecked exception....so this code must give exception while running.
