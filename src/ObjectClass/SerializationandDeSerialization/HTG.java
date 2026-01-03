package ObjectClass.SerializationandDeSerialization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class HTG {

    public static void main(String[] args) {

        try {

            GFG gfg = new GFG("GreekForGreek");

            FileOutputStream fileOutputStream = new FileOutputStream("file.txt");
            //  FileInputStream fileInputStream = new FileInputStream("file.txt");

            // ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(gfg);
            objectOutputStream.close();
            fileOutputStream.close();

        } catch (Exception exception) {
            exception.printStackTrace();
        }

        try (FileInputStream fileInputStream = new FileInputStream("file.txt");
             ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream)) {

            GFG deserializedGFG = (GFG) objectInputStream.readObject();
            System.out.println("Deserialized GFG: " + deserializedGFG);
        } catch (Exception exception) {
            exception.printStackTrace();


        }

    }
}
