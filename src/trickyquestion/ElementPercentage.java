package trickyquestion;

import java.text.DecimalFormat;

public class ElementPercentage {

    // Find percentage of UpperCase Letters, LowerCase Letters, Digits and Special Characters in String ?
    public static void StringChar(String s){

        int len = s.length();
        int upperCase  = 0;
        int lowerCase = 0;
        int digit =0;
        int specialChars =0;

        for(int i=0; i<len; i++){

            char ch = s.charAt(i);

            if(Character.isUpperCase(ch)){
                upperCase++;
            } else if (Character.isLowerCase(ch)) {
                lowerCase++;
            } else if (Character.isDigit(ch)) {
                digit++;
            }else {
                specialChars++;
            }

        }
        double upercasecaseperc = (upperCase * 100.0)/len;
        double lowercaseseperc = (lowerCase * 100.0)/len;
        double isdigit = (digit * 100.0)/len;
        double specialcharper = (specialChars * 100.0)/len;

        DecimalFormat format = new DecimalFormat("##.##");

        System.out.println(format.format(upercasecaseperc));
        System.out.println(format.format(lowercaseseperc));
        System.out.println(format.format(isdigit));
        System.out.println(format.format(specialcharper));




    }


    public static void main(String[] args) {
        StringChar("In java");

    }
}
