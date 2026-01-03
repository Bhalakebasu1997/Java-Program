package p2.inter;

public class spaceReserve {
    public static void main(String[] args) {
        String s= "Welcome to Java Code";
     //   output :  edocava jo temo clew;

            char [] inputarray = s.toCharArray();
            char [] result = new char[inputarray.length];

     for(int i=0; i<inputarray.length; i++){
            if(inputarray[i]== ' ') {
                result[i] = ' ';
            }
     }

     int j = result.length-1;
     for(int i=0; i<inputarray.length; i++){
            if(inputarray[i]!=' '){
                if(result[j]==' '){
                    j--;
                }
                result[j]= inputarray[i];
                j--;
            }
     }

        System.out.println(String.valueOf(result));
    }
}
