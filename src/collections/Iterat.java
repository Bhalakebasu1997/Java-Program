package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class Iterat {
    public static void main(String[] args) {

        ArrayList arrayList = new ArrayList();
        arrayList.add(3);
        arrayList.add(23);
        arrayList.add(14);
        arrayList.add(56);

        System.out.println(arrayList);

        ListIterator li = arrayList.listIterator(arrayList.size());

        while(li.hasPrevious()){
            System.out.print(li.previous()+ " ");
        }

//        int  it = arrayList.size()-1;
//
//        while (it>=0){
//            System.out.println(arrayList.get(it));
//            it--;
//        }

    }
}
