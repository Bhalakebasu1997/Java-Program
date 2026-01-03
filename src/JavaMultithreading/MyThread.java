package JavaMultithreading;

// why use Thread, Runable which condition u use
//suppose : two class A, B,
//        A extends B class. but I want create Thread of A class.
//we know in java not support multiple inheritance .

public class MyThread  extends Thread{

    public void run(){
        try {
            Thread.sleep(1000);
            System.out.println("value is printed by run" );
            System.out.println(Thread.currentThread().getState());
        } catch (InterruptedException e) {
            System.out.println(e);
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        // we see flow of Thread Life cycle. Thread having state enum ,
        // --> new, runnable, RUNNABLE,  BLOCKED, WAITING, TIMED_WAITING, TERMINATED
        MyThread myThread = new MyThread();
        System.out.println(myThread.getState());
        myThread.start();
        System.out.println(myThread.getState());
        Thread.sleep(5000);
        System.out.println("after 5000");
        System.out.println(myThread.getState());
//        t.join() --> main method will wait for t1 to get finish.
        myThread.join();
        System.out.println(Thread.currentThread().getState());

    }
}
