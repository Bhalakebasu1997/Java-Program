package JavaMultithreading;

public class A extends B implements Runnable{
    @Override
    public void run() {
        System.out.println("Thread after run ");
    }

    public static void main(String[] args) {
        A a = new A();
        Thread t = new Thread(a);
        System.out.println("Thread run before start ");
        t.run();
        System.out.println("Thread run end ");
    }

}
