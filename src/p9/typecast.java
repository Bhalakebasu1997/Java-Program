package p9;

class A{

    public A(){
        System.out.println("print the vlaue A");
    }

    public void show1(){
        System.out.println("Print the value show1");
    }

}
class B extends A{


    public B (int x){
        System.out.println("print the value x");
    }

    public void show2(){
        System.out.println("print the value show2");
    }

    public B(){
        super();
        System.out.println("Print the value B");
    }


}


public class typecast {

    public static void main(String[] args) {

         B b = new B();
           b.show1();

         B b1 =(B)new A(); // downcasting
     //   b1.show1();
        b.show2();

        A a = new B(); // upcasting
        a.show1();
    }

}
