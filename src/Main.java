import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class Main {

    public static void main(String[] args) throws Exception, CloneNotSupportedException{

       Myschool creatobject = Myschool.creatobject();
//        Myschool creatobject1 = Myschool.creatobject();
//
        System.out.println(creatobject.hashCode());
//        System.out.println(creatobject1.hashCode());
//
//        MyBatch myBatch = MyBatch.createBatch();
//        System.out.println(myBatch.hashCode());
//        System.out.println(myBatch.hashCode());
//
//        System.out.println("Hello world!");

//        Constructor<Myschool> constructor = null;
//        try {
//            constructor = Myschool.class.getDeclaredConstructor();
//            constructor.setAccessible(true);
//        } catch (NoSuchMethodException e) {
//            throw new RuntimeException(e);
//        }
//        Myschool myschool = constructor.newInstance();
//        System.out.println(myschool.hashCode());


//        MyTeach instance = MyTeach.INSTANCE;
//        System.out.println(instance.hashCode());
//
//        MyTeach instance1 = MyTeach.INSTANCE;
//        System.out.println(instance1.hashCode());

//      Serialization and deSerialization
//        Myschool m1 = Myschool.creatobject();
//        ObjectOutputStream oss = new ObjectOutputStream(new FileOutputStream("abc.ab"));
//        oss.writeObject(m1);
//        System.out.println("Serialization has been done");
//
//
//        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("abc.ab"));
//        Object o = ois.readObject();
//        System.out.println(o.hashCode());


        Myschool myschool = (Myschool) creatobject.clone();
        System.out.println(myschool.hashCode());


    }
}