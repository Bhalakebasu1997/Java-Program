import javax.sound.midi.Soundbank;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Type {
    public static void main(String[] args) {


        int [] a = {3,4,6,5,7,99};

        List<String> list =  new ArrayList(Arrays.asList(a));
       // list.remove(2);
      //  list.remove();

        System.out.println(list);

//        Supplier sup = ()-> "hello world";
//        String result = sup.get();
//        We call a get method on supllier to obtain the result.
//                Finnally, we print the
//        System.out.println(result);
//
//        Consumer<Integer> cons = (number)-> System.out.println("Number" + number);
//        cons.accept(45);
//



        // // Define a Supplier of String
        // Supplier<String> supplier = () -> "Hello, world!";

        // // Get the result from the Supplier
        // String result = supplier.get();

        // // Print the result
        // System.out.println(result);

//        Consumer<Integer> consumer = (number) -> System.out.println("Number: " + number);
//
//        // Use the Consumer to perform an operation
//        consumer.accept(42);
    }
}
