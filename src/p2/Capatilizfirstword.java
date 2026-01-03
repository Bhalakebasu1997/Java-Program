package p2;

public class Capatilizfirstword {

    public static void capatilized(String st){
        String s4 = "";
        String [] s5 = st.split("\\s");

        for(String s : s5){
            String t1 = s.substring(0, 1).toUpperCase();
            String t2 = s.substring(1).toLowerCase();
            s4 = s4 + t1+ t2 + " ";
        }
        System.out.println(s4);
    }


    public static void main(String[] args) {
        capatilized("java naveen code");

//        if(System.out.printf("hello world \n")==null){
//        }

//        if(System.out.append("Hello")==null){
//        }

//        if(System.out.append("Hello World \n").equals(null)){
//        }




    }
}
