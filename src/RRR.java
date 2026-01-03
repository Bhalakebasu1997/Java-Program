class A{
    void m1(){
        System.out.println("In A m1");
    }
}
class B extends A {
    void m1(){
        System.out.println("In B m1");
    }

    void m2(){
        System.out.println("In m2 B");
    }
}

public class RRR {

    public static void main(String[] args){
    A a = new B();
    //A a = new A();
  //  B a = new B();
 //   B a = (B) new A();
        a.m1();

    }



}
