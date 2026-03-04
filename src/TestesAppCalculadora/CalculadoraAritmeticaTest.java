package TestesAppCalculadora;

import FontesAppCalculadora.CalculadoraAritmetica;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraAritmeticaTest {

    //Atributos de comparação de resultado
    private double resultadoReal;
    private double resultadoEsperado;
    static int cont = 0;


    @Test
    public void testeSomar2com3() {
        System.out.println("Iniciando teste de número" + ++cont);
        resultadoEsperado = 5;
        CalculadoraAritmetica  calc = new CalculadoraAritmetica();
        resultadoReal = calc.somar(2,3);
        assertEquals(resultadoEsperado, resultadoReal, 0);
    }


    @Test
    public void testeSubtracao3com3() {
        System.out.println("Iniciando teste de número" + ++cont);
        resultadoEsperado = 0;
        CalculadoraAritmetica  calc = new CalculadoraAritmetica();
        resultadoReal = calc.subtrair(3,3);
        assertEquals(resultadoEsperado, resultadoReal, 0);
    }


    @Test
    public void testeMultiplicar2com3() {
        System.out.println("Iniciando teste de número" + ++cont);
        resultadoEsperado = 6;
        CalculadoraAritmetica  calc = new CalculadoraAritmetica();
        resultadoReal = calc.multiplicar(2,3);
        assertEquals(resultadoEsperado, resultadoReal, 0);
    }

    @Test
    public void testeDividir3por7() {
        System.out.println("Iniciando teste de número" + ++cont);
        resultadoEsperado = 0.4285;
        CalculadoraAritmetica  calc = new CalculadoraAritmetica();
        resultadoReal = calc.dividir(3,7);
        assertEquals(resultadoEsperado, resultadoReal, 0.0001);
    }


}
