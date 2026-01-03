package p2.inter;

public class II {

    public static void main(String[] args) {

        int []it = {4, 2, 5, 7, 6, 8};

        for(int i=1; i<it.length-1; i++){
            if(it[i]>it[i-1] && it[i]<it[i+1]){
                System.out.println(it[i]);
            }
        }
    }
}
