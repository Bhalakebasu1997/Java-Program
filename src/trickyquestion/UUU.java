package trickyquestion;

public class UUU {

    public void create(int x, int y){
        System.out.println(x-y);
    }

    public void create(Integer x, Integer y){
        System.out.println(x+y);
    }
    public static void main(String[] args) {
        // Online Java Compiler
// Use this editor to write, compile and run your Java code online
        UUU a = new UUU();
                a.create((Integer)10, (Integer)20);
                //
            //    a.create(Integer.valueOf(10), Integer.valueOf(30));
            a.create(20, 40);
            }
        }

