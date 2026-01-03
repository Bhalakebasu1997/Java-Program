package collections;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.TreeSet;

public class sort {


    // using for loop sort the Integer array.
    public static void main(String[] args) {
        int it1 [] ={ 1,24,5,6,7,4,35};
        int it2 [] = {34,5,78,87,13,12};
        TreeSet <Integer> t = new TreeSet();
   //   List<int[]> list = Arrays.asList(it1, it2, it1);
        for(int i=0; i<it1.length; i++){
            t.add(it1[i]);
        }

        for(int i=0; i<it2.length; i++){
            t.add(it2[i]);
        }

        System.out.println(t);

    }
}
