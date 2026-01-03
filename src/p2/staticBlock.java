package p2;

import java.util.Objects;

public class staticBlock {
    static {
        System.out.println("first static block");
        int it = 10;
        System.out.println(it);
    }

    public static void main(String[] args) {
        System.out.println("main method print");

        StringBuilder result = new StringBuilder();
        for(int i=0; i<10; i++){
            result.append("result ").append(i).append(", ");
        }
        System.out.println(result);


//        String na =null;
//       Integer length=  na.length();
//        System.out.println(length);  // It will give the NullPointerException
//
    }

    String name;
    int age;
    @Override
    public int hashCode(){
        return Objects.hash(name, age) ;
    }

    static {
        System.out.println("Second static Block ");
    }




}
