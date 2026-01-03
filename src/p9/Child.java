package p9;

public class Child extends Super {

    public void create(){
        System.out.println("m1");
        super.create();
    }

    public static void main(String[] args) {
//        Super a = new Super();
//        a.create();
//        Child child = (Child) new Super();
//        child.create();
//        Super s = new Super();
//        s.create();

//        a.create();
        Child child = new Child();
        child.create();

    }



}
