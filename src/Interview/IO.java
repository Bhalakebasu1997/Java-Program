package Interview;

public class IO {

    static int i;

    public static void main(String[] args) {
        String st1 = "hello";  String st2 = "Java";
        int i =10, j =20;

        System.out.println(i+j); // 30
        System.out.println("i+j"); // i+j
        System.out.println(st1+i); // hello10
        System.out.println(st1+i+j); // hello1020
        System.out.println(i+j+st1); // 30hello
        System.out.println(st1+i*j); // hello200
    //    System.out.println(st1+i-j); // hello10 - 20;
        System.out.println(st1+i+j+st2); // hello1020java

      //  System.out.println(fun());
        int ir;
  //      System.out.println(ir);

    }

    public int fun(){
        return 20;
    }
}
