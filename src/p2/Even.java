package p2;

public class Even {

    public static void main(String[] args) {
        String st ="Hello yess world";
        String [] st1 = st.split(" ");
       //String  [] s = st.split(" ");

        for(String st2 : st1){
            if(st2.length() % 2==0){

                System.out.println(st2);
            }
        }

    }
}
