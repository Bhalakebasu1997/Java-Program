package trickyquestion;

public class findmaxmin {

    // Find out Max and min number of three positive Number.
    public static void findmaxnum(int a, int b, int c){
        int max =0;
        while (a>0 || b>0 || c>0) {
            a--;
            b--;
            c--;
            max++;
//            System.out.println("a"+a+"b"+b+"c"+c);
        }
        System.out.println(max);
    }

    public static void findmin(int a, int b, int c){
        int min =0;
        while (a>0 && b>0 && c>0) {
            a--;
            b--;
            c--;
            min++;
        }
        System.out.println(min);
    }




    public static void main(String[] args) {


        findmaxnum(1,10,23);
        findmaxnum(0,11,0);

        findmin(1,33,56);


    }
}
