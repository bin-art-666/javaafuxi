package lilunTest;

public class test implements AA, BB{
    public static void main(String[] args) {
//        String s1 = "ABC";
//        String s2 = "abc";
//        String s3 = s1.concat(s2);
//        System.out.println(s3);

        String s = "tommy";
        Object o = s;
        sayHello(o);
        sayHello(s);
    }

    public static void sayHello(String to){
        System.out.println(String.format("Hello,%s",to));
    }
    public static void sayHello(Object o){
        System.out.println(String.format("Welcome,%s",o));
    }
}
