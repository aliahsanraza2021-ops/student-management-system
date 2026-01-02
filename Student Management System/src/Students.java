// Students.java
public class Students {
    int rollNo;
    String name;
    double cgpa;
    public Students() {

    }
    public Students(int rollNo,String name){
        this.name=name;
        this.rollNo=rollNo;
    }
    public Students(int rollNo,String name,double cgpa){
        this.name=name;
        this.rollNo=rollNo;
        this.cgpa=cgpa;
    }
}
