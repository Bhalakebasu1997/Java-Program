package Interview;

public class AA {
    static int i =0;
    public static void main(String[] args) {
            changeValue(i);
    //    System.out.println("valuee"+ fun());
        System.out.println(i);
    }
//    static int fun(){
//       static int it  = 0; // compile time error.
//        return ++ it;
//    }

    public static void changeValue(int i){
        i=50;
    }


    // static ,  access modifier , abstract
}
