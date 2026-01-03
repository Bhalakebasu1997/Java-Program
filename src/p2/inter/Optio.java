package p2.inter;

import java.util.Optional;

public class Optio{

    public static void main(String[] args) {
        String st = "";
        Optional <String> il =  Optional.ofNullable(st);
        // NoSuchElementException No value present.

        if(il.isPresent()){
            System.out.println(il.get());
        }else {
            String s = il.orElse("Default");
            System.out.println("value is not present"+ s);
        }

    }
}
