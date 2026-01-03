package collections;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public class Hasset {

    public static void main(String[] args) {


        List<Integer> intvalu = Arrays.asList(1,3,4,56,13,56);
        List<String> list = Arrays.asList("Deepika", "rahul", "kumar");
        HashSet  hashSet = new HashSet(list);
        hashSet.addAll(intvalu);
        hashSet.add(10);
        hashSet.add(null);
        hashSet.add("deepak");
        hashSet.add(15);
        hashSet.add(true);

        hashSet.add(23);
        hashSet.add(12);

        hashSet.remove("deepak");

        System.out.println(hashSet.contains("deepak"));
  //      hashSet.clear();

//        public boolean add(E e) {
//            return map.put(e, PRESENT)==null;
//        }

        System.out.println(hashSet);

        Iterator iterator =  hashSet.iterator();

        while (iterator.hasNext()){
            Object next = iterator.next();
            System.out.println(next);
        }
    }
}
