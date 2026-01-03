import java.io.Serializable;

public class Myschool implements Serializable, Cloneable  {

    private static Myschool value;
    private Myschool(){

        if(value!=null){
            throw new RuntimeException("You are trying to break singleton pattern ");
            //Caused by: java.lang.RuntimeException: You are trying to break singleton pattern
        }
    }

    public static Myschool creatobject(){

        if (value==null){
            synchronized(Myschool.class) {
                if (value == null) {
                    value = new Myschool();
                }
            }
        }
        return value;
    }


    // if you want to same object then we can implement readResolve during Desirialization
    public Object readResolve(){
        return value;
    }

    public Object clone() throws CloneNotSupportedException {
//        return super.clone();
        return value;
    }

}
