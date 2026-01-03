package Interview;

abstract class Parent {
    public  abstract void printMessage();
}

public class Child extends Parent {

    @Override
    public void printMessage() {

    }

    public static void main(String[] args) {
     //   Parent p= new Parent() ;
        Parent parent = new Child();  // compile error
        Child  child = new Child(); //
//        Child cp = new Parent();




    }
}
