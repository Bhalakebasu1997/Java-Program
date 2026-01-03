package p2;

public class Tanya {
    public static void main(String[] args) {

        String st1 = "Anita";
        String st2 = "niAta";
        int[] count = new int[240];
        for (int i = 0; i < st1.length(); i++) {
            count[st1.charAt(i)]++;
            count[st2.charAt(i)]--;
        }
        boolean isangar = true;
        for (int i = 0; i < count.length; i++) {

            if (count[i] != 0) {
                isangar = false;
                break;
            }}

        if(isangar){
            System.out.println("Both String are angrams");
        } else {
            System.out.println("Both String are not Anagrams");
        }
    }}





