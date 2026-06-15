package person;

public class Person {
    String name;
    int ID;

    public Person() {}
    public Person(String name, int ID) {
        this.name = name;
        this.ID = ID;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getID() {
        return ID;
    }
    public void setID(int ID) {
        this.ID = ID;
    }

    public void print(){
        System.out.println("Name: " + name);
        System.out.println("ID: " + ID);
    }
}
