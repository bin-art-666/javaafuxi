package Doll;

public class doll {
    String name;

    public doll(String name){
        this.name=name;
    }

    public  String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public void speak(){
        System.out.println(name);
    }
}
