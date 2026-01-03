package p2.inter;

public class HelloWorld {

    public static void main(String[] args) {

        String st = "Java Code";
System.out.println(st.charAt(0));
  //      char [] ch = st.toCharArray();

        String rever = "";

        for(int i=st.length()-1; i>=0; i--){
        //    st.charAt(i);
            // rever =rever + ch[i];
            rever = rever+st.charAt(i);
        }
        System.out.print(rever);

    }
  
}
