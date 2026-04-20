package J060.model;

public class Student {

    //멤버변수
    private String name;
    private String id;
    //생성자

    public Student(String name, String id){
        this.name = name;
        this.id = id;
    }
    //getter setter
    public String getSid(){
        return id;
    }
    public String getName(){
        return name;
    }
    //to String

    public void setName(String name) {
        this.name = name;
    }

    public void setId(String id) {
        this.id = id;
    }
}
