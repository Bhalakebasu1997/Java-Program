package p3;

public class HelloWorld {

   private static HelloWorld value;

   private HelloWorld(){

   }

   public static HelloWorld create(){
       if(value==null){

           value =  new HelloWorld();
       }
       return value;
   }


    public static void main(String[] args) {

        HelloWorld valur=  HelloWorld.create();
        System.out.println(valur.hashCode());

        HelloWorld vau = HelloWorld.create();
        System.out.println(vau.hashCode());

    }
}
