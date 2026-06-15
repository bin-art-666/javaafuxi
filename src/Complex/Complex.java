package Complex;

public class Complex {
    double real;
    double imag;

    public Complex(double real, double imag) {
        this.real = real;
        this.imag = imag;
    }

    public Complex() {}

    public void setComplex(double real, double imag) {
        this.real = real;
        this.imag = imag;
    }

    public void print(){
        System.out.println("(" + real + "," + imag + ")");
    }

    public static Complex add(Complex a, Complex b){
        return new Complex(a.real+b.real, a.imag+b.imag);
    }

    public static Complex sub(Complex a, Complex b){
        return new Complex(a.real-b.real, a.imag-b.imag);
    }

    public static Complex mul(Complex a, Complex b){
        return new Complex(a.real*b.real - a.imag*b.imag, a.imag*b.real + a.real*b.imag);
    }

    public static Complex div(Complex a, Complex b){
        Complex result = new Complex();
        double a1 = a.real;
        double a2 = a.imag;
        double b1 = b.real;
        double b2 = b.imag;

        Complex tempA = new Complex(a1, a2);
        Complex tempB = new Complex(b1, -b2);

        Complex tempResult = Complex.mul(tempA, tempB);
        result.real = tempResult.real /(b1 * b1 + b2 * b2);
        result.imag = tempResult.imag /(b1 * b1 + b2 * b2);

        return result;
    }
}
