package thinkingquestions;

public class Demo {
        public int get(int x){
            System.out.println("I print int type");
            return 10;
    }
        public static void main(String[] args) {
            Temo temo = new Temo();
            temo.get(2);

        }
    }


class Temo extends Demo {
    public int get(Integer y) {
        System.out.println("I print Integer type");
        return 30;
    }
}
