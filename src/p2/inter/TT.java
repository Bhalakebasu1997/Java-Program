package p2.inter;

public class  TT {
    public static void main(String[] args) {
        String st = "island";
        String st3 = "(#54335e Java (* code 2345^&&* yuuhhj";


//        @sland
        char[] ch = st.toCharArray();


//        for (int i = 0; i < ch.length ; i++) {
//                if (ch[i] == 'a' || ch[i] == 'e' || ch[i] == 'i' || ch[i] == 'o' || ch[i] == 'u') {
//                    System.out.print('@');
//                }else {
//                    System.out.print(ch[i]);
//                }

        String s = st.replaceAll("[aeiouAEIOU]", "@");
        System.out.println(s);
        String s1 = st3.replaceAll("[^a-zA-Z]", "");

        System.out.println(s1);
        System.out.println(st);



    }


}
