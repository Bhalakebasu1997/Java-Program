public class Hello {
    public static void main(String[] args) {

        String st1 = "This is not String";
        StringBuilder stb = new StringBuilder();
        for(int i=0; i<st1.length(); i++) {
            boolean isvalue = false;
            char chars = st1.charAt(i);
            for (int j = 0; j < stb.length(); j++) {
                if (stb.charAt(j) == chars) {
                    isvalue = true;
                    break;}}
            if (!isvalue) {
                stb.append(chars);
            }
        }
            System.out.println(stb.toString());
    }
}
