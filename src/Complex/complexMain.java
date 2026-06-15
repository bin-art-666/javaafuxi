package Complex;

public class complexMain {
    public static void main(String[] args) {
        Complex a = new Complex(1.0, 1.0);
        Complex b = new Complex(1.0, 2.0);

        Complex c = Complex.add(a, b);
        Complex d = Complex.sub(a, b);
        Complex e = Complex.mul(a,b);
        Complex f = Complex.div(a,b);

        c.print();
        Complex.add(a,b ).print();
        Complex.div(a,b).print();
        Complex.mul(a,b).print();
        Complex.div(a,b).print();
    }
}
