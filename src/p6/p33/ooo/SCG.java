package p6.p33.ooo;

public final class  SCG {

    private final int id;
    private final String name;

    private final School school;

    public SCG(int id, String name, School school){
        this.id= id;
        this.name= name;
     //   this.school = school;
        this.school= new School();
       this.school.setSv(school.getSv());

    }

    public int getid(){
        return id;
    }

    public String getName(){
        return name;
    }

    public School getSchool(){
        return school;
    }


}
