package person;

public class Main {
    public static void main(String[] args){
        Person p1 = new Person("Mike", 123453);
        System.out.println(p1.getName());
        Person p2 = new Person("Dani", 123456);

        System.out.println(p2.getName());
        System.out.println(p2.getID());

        Person p3 = new Employee("Tom", 1211, "Microsoft");
        System.out.println(p3.getName());
        System.out.println(p3.getID());

        //Employee p4 = new Person("Mike");
        //不能将一个父类对象直接赋值给子类引用

        Employee emp = new Employee("Dani", 213223, "DEC");
        System.out.println(emp.getName());
        System.out.println(emp.getID());
    }
}
