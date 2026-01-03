package p2.inter;

import javax.swing.text.html.parser.Entity;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Num {
    public static void main(String[] args) {

        // using algo
//        int num = 34534;
//        int rev = 0;
//        while(num!=0){
//            rev=rev*10+num%10;
//           num = num /10;
//        }
//
//        System.out.println(rev);
//        // using StringBuffer method
//
//        int num2 = 12345;
//        System.out.println(new StringBuffer(
//                String.valueOf(num2)
//        ).reverse());


//        int a[] = { 1,2,4,5,6,7,8,9,10};
//        int count = 0;
//        for(int i=0; i<a.length; i++){
//          count= count+a[i];
//        }
//
//        System.out.println(count);
//        int count1 = 0;
//        for(int j=1; j<=10; j++){
//            count1 = count1+j;
//        }
//
//        System.out.println(count1);
//        System.out.println("missing number " +(count1-count));



String[] s = {"Java", "JavaScript", "Ruby", "C", "Python", "Java"};

        // compare each element : O(n);
        StringBuffer stringBuffer = new StringBuffer();
        HashSet hashSet =  new HashSet();
for(int i=0; i<s.length; i++){
//    for(int j=i+1; j<s.length; j++){
//        if(s[i].equals(s[j])){
//            System.out.println("duplicate Elements ==> "+s[i]);
//            stringBuffer.append(s[i]);
//
//        }

        if(!hashSet.contains(s[i])){
            stringBuffer.append(s[i]+ ",");
        }



}
        System.out.println(stringBuffer);

        // using HashSet : Java Collection: it stores unique values : O(n)
//
//        Set<String> stringSet = new HashSet<String>();
//            for(String string : s){
//                if(!stringSet.add(string)){
//                    System.out.println(string);
//                }
//            }

          //   using HashMap O(2n)
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();

            for(String string : s){
            //    if(hashMap.get(string))
                Integer integer = hashMap.get(string);
                if(integer==null){
                    hashMap.put(string, 1);
                }else {
                    hashMap.put(string, ++integer);
                }
            }


        Set<Map.Entry<String, Integer>> entries = hashMap.entrySet();
         for( Map.Entry<String, Integer> entrySet : entries) {
             if(entrySet.getValue()==1){
                 System.out.println("Get Value  ==>" +entrySet.getKey() +" "+ entrySet.getValue());
             }
         }

     //   System.out.println(hashMap);

   }
}
