package trickyquestion;

public class printwithblankmain {


//    static will be store in common memory location.
//    will be loaded. once class the loaded.
    public static int printString(){
        System.out.println("hello World");
        return 1;
    }

    static int t = printString();

    public static void main(String[] args) {
//        System.out.println("hello");

    }
}
