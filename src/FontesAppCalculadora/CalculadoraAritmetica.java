package FontesAppCalculadora;

public class CalculadoraAritmetica implements Calcular {

    private double resultadoConta;

    @Override
    public double somar(double a, double b) {
        resultadoConta = a + b;
        return resultadoConta;
    }

    @Override
    public double subtrair(double a, double b) {
        resultadoConta = a - b;
        return resultadoConta;
    }

    @Override
    public double multiplicar(double a, double b) {
        resultadoConta = a * b;
        return resultadoConta;
    }

    @Override
    public double dividir (double a, double b) throws ArithmeticException {
        if (b == 0.0) {
            throw new ArithmeticException();
        }
        resultadoConta = a / b;
        return resultadoConta;
    }

}
