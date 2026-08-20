package AJP.Exercise;

public class Students{
    public int id;
    public String name;
    public int salary;
    public int marks;
    public int attendance;
    public Students(int id, String name, int salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public Students(int id, String name){
        this.id = id;
        this.name = name;
    }
    public Students(int id, String name,int marks, int attendance){
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.attendance = attendance;
    }
}
