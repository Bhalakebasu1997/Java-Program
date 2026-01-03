package collections;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.TreeSet;

public class Sample {

    public static void main(String[] args) {

        Integer [] it1 = {23,5,66,6,22,44};
        Integer [] it2 = {3,54,6,66,33};

       // List<int[]> list = Arrays.asList(it1);
        List<Integer> it3 = Arrays.asList(it1);
//        List<Integer> it4 = Arrays.asList(it2);



        TreeSet treeSet = new TreeSet();


        for(int i=0; i<it1.length; i++){
                treeSet.add(it1[i]);
        }
        for(int j=0;j<it2.length; j++){
            treeSet.add(it2[j]);
        }
//        treeSet.addAll(it3);
//        treeSet.addAll(it4);

        HashMap hashMap = new HashMap();
       // hashMap.putAll(it3, Math.addExact());




        System.out.println(treeSet);


    }

}
