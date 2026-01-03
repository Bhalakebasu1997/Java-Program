package sineriobasedques;

public abstract class B implements I {

//    @Override
//    public int create(int a){
//        return a;
//    }




    public static void main(String[] args) {
        // we can use Anonymous class throu implement the class.

// Instance of an anonymous class that extends B is created and assigned to a reference of type I
 //
/*
        I va = new B() {
            @Override
            public String value(int a) {
                return "Hello";
            }
        };
*/

        I iv = (int a) -> {
            System.out.println(a);
            return "hello";
        };


        //value method of the anonymous class is invoked through the va reference, and the result "Hello" is printed
        System.out.println(iv);


    }
}
