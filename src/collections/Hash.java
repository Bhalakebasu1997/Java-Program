package collections;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class Hash {

    public static void main(String[] args) {


        List list= new ArrayList();
        list.add(12);
        list.add(33);
        list.add(234);
        list.add(43);
        System.out.println(list);

        Map map = new HashMap();

        map.put(101, "deepak");
        map.put(102, "amit");
        map.put(103, "kamal");
        System.out.println(map);

   //     map.clear();
//        System.out.println(map.containsKey(102));
        System.out.println(map.get(102));
        System.out.println(map.remove(102));
   //     System.out.println(map.replace(102, "anil"));
//        System.out.println(map);
        System.out.println(map.size());
    }

}
