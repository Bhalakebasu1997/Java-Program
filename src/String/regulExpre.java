package String;

public class regulExpre {
    public static void main(String[] args) {

        String st = "J a^%^&*( v $%^%&a";
        String st1 = st.replaceAll("[^a-zA-Z0-9]", "");
        System.out.println(st1);


        // Remove Duplicate Characters in String
        String str = "Programming";

        StringBuilder stringBuilder = new StringBuilder();
        str.chars().distinct().forEach(c->stringBuilder.append((char) c));
        System.out.println(stringBuilder);

        StringBuffer stringBuffer = new StringBuffer();
        str.chars().distinct().forEach(c->stringBuilder.append((char) c));


        String st223 = "Basavaaaajaaasssvarj";
        StringBuilder stringBuilder1 = new StringBuilder();
        st223.chars().distinct().forEach(e->stringBuilder1.append((char)e));
        System.out.println(stringBuilder1);

    }
}
