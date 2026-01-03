package p2;

import java.util.ArrayList;




public class R {
    public static void main(String[] args) {


        ArrayList<Integer> in = new ArrayList<Integer>();
        in.add(2);
        in.add(4);
        in.add(23);
        in.add(45);
        in.add(20);
        Integer value = in.stream().sorted().findAny().orElseThrow(null);
        System.out.println(value);

    }

}
