package p2.inter;

public class RotatingArray {

    public static void main(String[] args) {

        int [] arr = {1,2,3,4,5};
        int position = 4;
        System.out.println(arr.length);

        int [] it = new int[arr.length];
        for(int i=0; i<arr.length; i++){
            int newpos = (i + position) % arr.length;
            System.out.println(newpos);
            it[newpos] = arr[i];
        }

        for(int num : it){
            System.out.print(num + ", ");
        }

    }
}
