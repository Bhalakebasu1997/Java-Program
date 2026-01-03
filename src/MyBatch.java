public class MyBatch {

    private static MyBatch value = new MyBatch();

    public static MyBatch createBatch(){
        return value;
    }
}
