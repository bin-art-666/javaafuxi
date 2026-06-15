package triangle;
import java.util.Scanner;

public class TriangleMain {
    public static void main(String[] args) {
        double a, b, c;
        Scanner sc = new Scanner(System.in);
        a = sc.nextDouble();
        b = sc.nextDouble();
        c = sc.nextDouble();

        Triangle t = new Triangle(a,b,c);
        System.out.println(t.area());
//        System.out.println(t.longL());
//        t.xingzhuang();
    }
}
