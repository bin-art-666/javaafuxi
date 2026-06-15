package chouxiang;

public class Fact implements Operator<Fact> {
    private long numerator;   // 分子
    private long denominator; // 分母（永远为正）

    public Fact(long numerator, long denominator) {
        if (denominator == 0) throw new IllegalArgumentException("分母不能为0");
        this.numerator = numerator;
        this.denominator = denominator;
        reduce(); // 构造时约分
    }

    private void reduce() {
        long gcd = gcd(Math.abs(numerator), denominator);
        numerator /= gcd;
        denominator /= gcd;
        if (denominator < 0) { // 保证分母为正
            numerator = -numerator;
            denominator = -denominator;
        }
    }

    @Override
    public void add(Fact other) {
        long newNum = this.numerator * other.denominator + other.numerator * this.denominator;
        long newDen = this.denominator * other.denominator;
        this.numerator = newNum;
        this.denominator = newDen;
        reduce();
    }

    @Override
    public void subtract(Fact other) {
        long newNum = this.numerator * other.denominator - other.numerator * this.denominator;
        long newDen = this.denominator * other.denominator;
        this.numerator = newNum;
        this.denominator = newDen;
        reduce();
    }

    @Override
    public void multiply(Fact other) {
        long newNum = this.numerator * other.numerator;
        long newDen = this.denominator * other.denominator;
        this.numerator = newNum;
        this.denominator = newDen;
        reduce();
    }

    @Override
    public void divide(Fact other) {
        if (other.numerator == 0) {
            throw new ArithmeticException("除以零");
        }
        long newNum = this.numerator * other.denominator;
        long newDen = this.denominator * other.numerator;
        this.numerator = newNum;
        this.denominator = newDen;
        reduce();
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}