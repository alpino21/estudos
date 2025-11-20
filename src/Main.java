import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double numero1;
        double numero2;
        String operaçao;
        double resultado = 0;

        System.out.print("Digite o primeiro numero: ");
        numero1 = input.nextDouble();

        System.out.print("Digite a operacao + = - = * = /: ");
        operaçao = input.next();


        System.out.print("Digite o segundo numero: ");
        numero2 = input.nextDouble();


        if (operaçao.equals("+")) {
             resultado = numero1 + numero2;

        } else if (operaçao.equals("-")) {
            resultado = numero1 - numero2;

        } else if (operaçao.equals("*")) {
             resultado = numero1 * numero2;

        } else if (operaçao.equals("/")) {
            resultado = numero1 / numero2;
        }
    System.out.println( resultado);

    }
}