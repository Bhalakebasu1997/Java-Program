package Interview;

class Vehical{
    int max;
    Vehical(int max){
        this.max=max;
    }

    public void drive(){
        System.out.println("Driving vehicle at max speed" +max);
    }

}


class PPA extends Vehical{


//    PPA(int max) {
//        super(max);
//    }

    PPA(int max){
        super(max);
        super.max = max;
    }

    public void drive(){
    //    System.out.println("Driving vehicle at max speed"+maxspeed);
    }

}


public class OUY {


    public static void main(String[] args) {

        PPA ppa = new PPA(200);


    }



}
