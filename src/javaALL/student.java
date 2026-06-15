package javaALL;

public class student implements Comparable<student>{
    String name;
    int homeIndex;

    public student(String name) {
        this.name = name;
        this.homeIndex = 0;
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

    @Override
    public int compareTo(student o) {
        return this.name.compareTo(o.name);
    }
}
