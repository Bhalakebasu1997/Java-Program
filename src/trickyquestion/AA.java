package trickyquestion;

public class AA {

    public void test(Integer are){
        System.out.println("This is test() main integer ref");
    }

    public void test(String s){
        System.out.println("This is test() with String ref");
    }


    public static void main(String[] args) {

        AA aa = new AA();
        aa.test((Integer) null);
//            aa.test("djlj");

    }
}
