package FontesAppCalculadora;

public class Main {
    public static void main(String[] args) {

        CalculadoraAritmetica calculadora = new CalculadoraAritmetica();

        //soma
        System.out.println(calculadora.somar(5, 5));;

        //Subtrair
        System.out.println(calculadora.subtrair(5, 5));;

        //Multiplicar
        System.out.println(calculadora.multiplicar(5, 5));;

        //Dividir
        try{
            System.out.println(calculadora.dividir(5, 0));
        }catch (ArithmeticException ex) {
            System.out.println("Divisao por zero");
        }



    }
}
