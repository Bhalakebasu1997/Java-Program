package p2.inter;

public class III {
    public static void main(String[] args) {

        int remainder =0;  int  reve =0;
        int num =121;
        int tem = num;

        while(num>0){
            remainder  = num % 10;
            reve = (reve*10) + remainder;
            num = num /10;
        }

        if(tem == reve){
            System.out.println("The Number is palindrom");
        }else {
            System.out.println("The Number is not palindrom");
        }
    }
}
