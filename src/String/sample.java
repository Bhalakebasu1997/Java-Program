package String;

public class sample {

    public static void main(String[] args) {

        String st = "java is not coding";

        StringBuilder stringBuilder = new StringBuilder();
        st.chars().distinct().forEach(e->stringBuilder.append((char)e));
        System.out.println(stringBuilder);
    }
}

