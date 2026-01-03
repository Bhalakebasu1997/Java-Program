package JavaMultithreading;

public class ThreadPrivo extends Thread{

    public ThreadPrivo(String s){
        super(s);
    }

    public void run(){
        for(int i=0; i<5; i++){
            System.out.println(Thread.currentThread().getName() + " - Priority" + Thread.currentThread().getPriority() + "-count:" + i);
            try{
                Thread.sleep(100);
            }catch (Exception e){
                System.out.println(e);
            }
        }
    }


    public static void main(String[] args) throws InterruptedException {

        ThreadPrivo threadPrivo = new ThreadPrivo("valmikha");
        ThreadPrivo threadPrivo1 = new ThreadPrivo("Ramesh");
        ThreadPrivo threadPrivo2 = new ThreadPrivo("Krishna");

        System.out.println(threadPrivo.getPriority());
        System.out.println(threadPrivo1.getPriority());
        System.out.println(threadPrivo2.getPriority());

        threadPrivo.setPriority(Thread.MIN_PRIORITY);
        threadPrivo1.setPriority(Thread.MAX_PRIORITY);
        threadPrivo2.setPriority(Thread.NORM_PRIORITY);
        threadPrivo.start();
        threadPrivo1.start();
        threadPrivo2.start();

    }
}
