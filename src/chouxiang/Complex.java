package chouxiang;

public class Complex implements Operator<Complex> {
    private double real;   // 实部
    private double imag;   // 虚部

    public Complex(double real, double imag) {
        this.real = real;
        this.imag = imag;
    }

    public Complex() {
        this(0, 0);
    }

    @Override
    public void add(Complex other) {
        this.real += other.real;
        this.imag += other.imag;
    }

    @Override
    public void subtract(Complex other) {
        this.real -= other.real;
        this.imag -= other.imag;
    }

    @Override
    public void multiply(Complex other) {
        // (a+bi)*(c+di) = (ac - bd) + (ad + bc)i
        double newReal = this.real * other.real - this.imag * other.imag;
        double newImag = this.real * other.imag + this.imag * other.real;
        this.real = newReal;
        this.imag = newImag;
    }

    @Override
    public void divide(Complex other) {
        // (a+bi)/(c+di) = (ac+bd)/(c^2+d^2) + (bc-ad)/(c^2+d^2)i
        double denominator = other.real * other.real + other.imag * other.imag;
        if (denominator == 0) {
            throw new ArithmeticException("除以零 (复数除数为零)");
        }
        double newReal = (this.real * other.real + this.imag * other.imag) / denominator;
        double newImag = (this.imag * other.real - this.real * other.imag) / denominator;
        this.real = newReal;
        this.imag = newImag;
    }

    // 可选：toString 方法便于输出
    @Override
    public String toString() {
        if (imag == 0) return real + "";
        if (real == 0) return imag + "i";
        return real + " + " + imag + "i";
    }
}