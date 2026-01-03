package Interview;

    abstract class  A {
    public abstract void tab();
}


public class UU  extends  A{

    @Override
    public void tab() {
        System.out.println("value is print by them");
    }

    public static void main(String[] args) {

A a  = new UU();
a.tab();

    }



}
