package JavaMultithreading;

public class ThreadYield extends Thread{

    public ThreadYield(String s){
        super(s);
    }

    public void run(){

        for(int i=0; i<=5; i++){
            System.out.println(Thread.currentThread().getName() + " is running");
            // provide change to another  thread execute
//            Ex: t2 is running
//            t1 is running
//            t2 is running
//            t1 is running
//            t2 is running
//            t1 is running
//            t2 is running
//            t1 is running
//            t2 is running
//            t1 is running
//            t2 is running
//            t1 is running
            Thread.yield();
        }
    }


    public static void main(String[] args) {
        ThreadYield threadYield = new ThreadYield("t1");
        threadYield.start();
        ThreadYield threadYield1 = new ThreadYield("t2");
        threadYield1.start();
        threadYield1.setDaemon(true);

//        ThreadYield threadYield = new ThreadYield("t1");
//        threadYield.start();
//        threadYield.setDaemon(true);
//        ThreadYield threadYield1 = new ThreadYield("t2");
//        threadYield1.start();
//        threadYield1.setDaemon(true);
//        note: waiting for threadYield1 commplete it task. then the terminate.

    }
}
