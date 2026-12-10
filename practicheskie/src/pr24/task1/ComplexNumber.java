package pr24.task1;

public class ComplexNumber implements Complex {

    private final double real;
    private final double imaginary;

    public ComplexNumber(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    @Override
    public double getReal() {
        return real;
    }

    @Override
    public double getImaginary() {
        return imaginary;
    }

    @Override
    public String toString() {
        return real + (imaginary < 0
                ? " - " + (-imaginary)
                : " + " + imaginary) + "i";
    }
}
