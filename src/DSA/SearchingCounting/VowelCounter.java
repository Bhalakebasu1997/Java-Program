package DSA.SearchingCounting;

// Count the number of vowels in an array of characters.

public class VowelCounter {

    public static void main(String[] args) {

        char[] arr1 = {'a', 'b', 'c', 'e', 'i', 'o', 'u'};  // Expected output: 5
        char[] arr2 = {'A', 'E', 'X', 'Y', 'U'};            // Expected output: 3

        System.out.println(countVowels(arr1));
        System.out.println(countVowels(arr2));
    }

    private static int countVowels(char[] arr2) {
        int count =0;
        for(char ch: arr2){
            if(vowel(ch)){
                count++;
            }
        }
        return  count;
    }

    private static boolean vowel(char ch) {

        return "AEIOUaeiou".indexOf(ch)!= -1;
    }
}
