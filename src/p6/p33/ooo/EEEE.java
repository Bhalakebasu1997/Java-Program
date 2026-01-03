package p6.p33.ooo;

public class EEEE {

    public static void main(String[] args) {

        School value = new School("ABC");

        SCG scg = new SCG(1, "rakesh", value);
        scg.getid();
        scg.getName();
        System.out.println("id " + scg.getid()+ " "+ scg.getName() +" " + scg.getSchool().getSv());

        value.setSv("xyz");
        System.out.println("id " + scg.getid()+ " "+ scg.getName() +" " + scg.getSchool().getSv());



    }
}
