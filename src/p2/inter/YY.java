package p2.inter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class YY {

    public static void main(String[] args) {

        CopyOnWriteArrayList<Integer> in = new CopyOnWriteArrayList();
        in.add(2);
        in.add(4);
        in.add(23);
        in.add(45);
        in.add(20);

        for(Integer va: in){
            in.remove(Integer.valueOf(45));
        }
        System.out.println(in);

        ArrayList<Integer> iij = new ArrayList();
        iij.add(2);
        iij.add(4);
        iij.add(23);
        iij.add(45);
        iij.add(20);

        for(Integer va: iij){
            iij.remove(va);
        }
        System.out.println(iij);

        Integer value = iij.stream().sorted((x,y)->y-x).skip(2).findAny().orElseThrow(null);
        System.out.println(value);

    }
}
