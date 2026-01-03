package JavaMultithreading;

public class MyThread1  extends Thread{

    public void run(){

            try {
                Thread.sleep(1000);
                System.out.println(Thread.currentThread().getState());
            } catch (InterruptedException e) {
                System.out.println(e);
//                throw new RuntimeException(e);
            }
    }

    public static void main(String[] args) {
        MyThread1 mmy = new MyThread1();
        mmy.start();
        // whatever your doing on the spot stop it thread.(main thread say like immeditely stop the thread MyThreadd1.
        mmy.interrupt();
    }
}
