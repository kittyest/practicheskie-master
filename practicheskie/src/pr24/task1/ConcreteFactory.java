package pr24.task1;

public class ConcreteFactory implements ComplexAbstractFactory {

    @Override
    public Complex createComplex() {
        return new ComplexNumber(0, 0);
    }

    @Override
    public Complex createComplex(double real, double imaginary) {
        return new ComplexNumber(real, imaginary);
    }
}
