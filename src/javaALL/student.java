package javaALL;

public class student {
    String name;

    public student(String name) {
        this.name = name;
    }

    public  String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "name:" +name + "\n";
    }
}
