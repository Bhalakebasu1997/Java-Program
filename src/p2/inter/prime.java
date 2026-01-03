package p2.inter;

public class prime {
    public static boolean creatprime(int n){

        if(n<2){
            return  false;
        }

        for(int i=2; i<n/2; i++){
            if(n%2==0){
                return false;
            }
        }
        return true;

    }


    public static void main(String[] args) {

        // prime Number 1 to 100 in java .

        for (int i=0; i<100; i++){
            if(creatprime(i)){
                System.out.println("This is number is prime"+i);
            }else {
                System.out.println("This is number is even number"+i);

            }
        }



    }
}
