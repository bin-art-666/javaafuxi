package triangle;

import java.util.concurrent.TransferQueue;

public class Triangle {
    double a, b, c;
    public Triangle(double a, double b, double c) {
        if(a+b<=c || a+c<=b || b+c<=a){
            System.out.println("Triangle Error");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public Triangle(){}

    public void set(double a, double b, double c){
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public void print(){
        System.out.println("(" + a + "," + b + "," + c + ")");
    }

    public double area(){
        double C = (a+b+c)/2;
      // 6 *  3 2 1
        double A = C*(C-a) * (C -b) * (C -c);
        A = Math.sqrt(A);
        return A;
    }

    public double longL(){
        return (a+b+c);
    }

    public void xingzhuang(){
        if(a==b && b==c){
            System.out.println("等边三角形");
        }else if(a==c || a==b || b==c){
            System.out.println("等腰三角形");
        }else if(a*a+b*b==c*c || a*a+c*c==b*b || b*b+c*c==a*a){
            System.out.println("直角三角形");
        }else{
            System.out.println("这是一个普通三角形");
        }
    }
}
