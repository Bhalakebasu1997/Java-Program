package PP3;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.stream.Collectors;


public class WWW {


    public static void main(String[] args) {
        byte[] b_arr = {71, 101, 101, 107, 115};
        Charset cs = Charset.defaultCharset();
        String s_byte_char = new String(b_arr, 1,3,cs);

        System.out.println(s_byte_char);

        char [] ch = {'G', 'e', 'e', 'k', 's'};
        String s = new String(ch, 2,3);
        System.out.println(s);

        int [] valu= {71, 101, 101, 107, 115};
        //  String s1 = new String();
        String  c233 =  String.valueOf(valu);
        System.out.println(c233);

        String collect = Arrays.stream(valu).mapToObj(Character::toString).collect(Collectors.joining());

        System.out.println(collect);

        StringBuffer stringBuffer = new StringBuffer("Geek");
        String string = new String(stringBuffer);
        System.out.println(string);

/* String Methods
    length();
    charAt(3);
    substring(3);
    substring(1,3);
    concat(s2) --> s1.concat(s2)
    indexOf("Share");  ==> index value.
    indexOf("play");  if character is not present it return ==> -1;
    indexOf("ea", 3);  // return
    lastIndexOf("a");
    .equals(Object);
    .equalsIgnoreCase(Object);
    compareTo(String);  ==> <, =, >
    compareToIgnoreCase(String)
    toLowerCase();
    toUpperCase();
    trim();
    replace(char oldChar, char newCar);
    contains(s2) // return boolean
    toCharArray();  ===> char[] ch = s.toCharArray();
    startsWith(s2)  ==> return true;


    Character Class : Methods

    isLetter(char ch); --> return boolean
    isDigit(char ch); --> return boolean
    isWhitespace(char ch); --> return boolean
    isUpperCase(char ch); --> return boolean
    isLowerCase(char ch); --> reutnr boolean
    toUpperCase(char ch); --> return char
    toLowerCase(char ch); --> return char
    toString(char ch); --> return String class Object the specified character value(ch); cannot pass ascii valu.
            Example :
            Character.toString('x');

    Character.charCount
        int code = 0X9000;
        int ans = Character.charCount(code); // 1 ,         // prints 2 if character is greater than 0x10000

        int code = 0x12456;

    charValue() -->  value of this character object.
    codePointAt(char[] a, int index)  ---> return index of the char array
    compare(char x, char y)  --> retun
            if x is less than y, it return a negative integer
            if x is equal to y , it return 0
            if x is greater than y, it returns a positive integer.

            Example : psvm(){
                    char x= 'a';
                    char y = 'b';
                    int result = compare(x, y);
                    System.out.println("Comparison result: " +result);
           }

           public static int compare(char x, char y){
                return Character.compare(x,y);
           }


    digit(char ch, int radix) --> character ch in the specified radix.
    Example :
            char c1 = '3', char c2 = '6';
            int in1 = Character.digit(c1, 5);

    equals (Object obj) --> boolean
    getDirectionality(char ch) --> Unicode directionality

    getNumericValue(Char ch) --> return int
    getNumericValue(int codepoint)  --> return int

    isAlphabetic(int codepoint) --> return boolean
    isDefined(char ch) --> return boolean (static boolean)
    isDefined(int codepoint) --> return boolean
    isIdentifierIgnorable(char ch)  --> return static boolean
            Example :
                        boolean isIgnorable = Character.isIdentifierIgnorable(ch);
                        //checks whether the specified character is ignorable in a Java identifier

    isLetterOrDigit(char ch) ---> static boolean
    isLetterOrDigit(int value) ---> static boolean
        Example  :
                 boolean isLetterOrDigit = Character.isLetterOrDigit(ch);

    isMirrored(ch)  --> return boolean
    isMirrored?(int codePoint)  --> return static boolean

    Example :
                boolean isMirrored = Character.isMirrored(ch);

    isSpaceChar(char ch)  --> return static boolean
    isSpaceChar?(int codePoint)  --> static boolean
                boolean isSpaceChar = Character.isSpaceChar(ch);

    isTitleCase?(int codePoint)  --> static boolean

    static boolean isUnicodeIdentifierPart?(char ch)










     value */

//        String s3 = "Learn share learn";
//        int ea = s3.indexOf("ea", 1);
//        System.out.println(ea);


        Character x = 'x';
        System.out.println(x.charValue());



    }
}
