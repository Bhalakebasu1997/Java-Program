package collections;

import java.util.*;

public class Hasset1 {

    public static void main(String[] args) {

        String [] s= {"Santosh", "Anil", "Rahul", "Akash", "Anilata"};
        List<String> list = Arrays.asList(s);
        String [] s1 = {"Kumar", "Vinod", "Ramesh", "Kamlesh", };
        TreeSet<String> hashSet = new TreeSet<>();
        List<String> list1 = Arrays.asList(s1);
//        for(int i=0; i<s.length; i++){
//            hashSet.add(s[i]);
//        }
//
//        for(int i=0; i<s1.length; i++){
//            hashSet.add(s1[i]);
//        }

        hashSet.addAll(list);
        hashSet.addAll(list1);

      //  hashSet.add(12);
        System.out.println(hashSet);

    }
}
