package p2.over;

public class B implements A{
    @Override
    public void create(int x) {
        x = x*x;
        System.out.println(x);
    }

    public static void main(String[] args) {

        B b = new B();
        b.create(40);

    }

}
