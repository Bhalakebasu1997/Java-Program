package p2.inter;

public class StringManipulation {

    public static void main(String[] args) {
        String st = "The rains have started  here";
        String st1 = "The rains have started here";

        System.out.println(st.length());

        System.out.println(st.charAt(3));

        System.out.println(st.indexOf('a'));
        System.out.println(st.indexOf('a', st.indexOf('a')+1));

        System.out.println(st.indexOf("have"));
        System.out.println(st.indexOf("there")); // -1

        // String comparision
        System.out.println(st.equals(st1));
        System.out.println(st.equalsIgnoreCase(st1));

        // subString
        System.out.println(st.substring(0, 9));

        //trim
        String  s = "  Hello world    ";
        System.out.println(s.trim());

        // join the two words
        System.out.println(s.replace(" ", ""));

        // 01/01/2017
        String string = "01-01-2017";
        System.out.println(string.replace("-", "/"));

        // split
        String s3 = "Hello_world_Test_Selenium";
        String [] strings = s3.split("_");
        StringBuffer stringBuffer = new StringBuffer();
        for(int i=0; i<strings.length; i++){
            System.out.println(strings[i]);
            stringBuffer.append(strings[i] + " ");
        }
        System.out.println(stringBuffer);


        //IMp
        String x = "hello";
        String y = "world";
        int a = 100;
        int b= 200;

        System.out.println(x+y);
        System.out.println(x+y+a+b);
        System.out.println(a+b+x+y);
        System.out.println(x+y+(a+b));

        x= x+y;
        y=x.substring(0, x.length()-y.length());
        x= x.substring(y.length());
        System.out.println("The value of a is " + x);
        System.out.println("The value of b is " +y);

    }
}
