//10.Faça um Programa que peça 2 números inteiros e um número real. Calcule e mostre:
//a. o produto do dobro do primeiro com metade do segundo .
//b. a soma do triplo do primeiro com o terceiro.
//c. o terceiro elevado ao cubo.

import java.util.Scanner;

public class InteiroParaReal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o primeiro número inteiro: ");
        int num1 = input.nextInt();

        System.out.print("Digite o segundo número inteiro: ");
        int num2 = input.nextInt();

        System.out.print("Digite um número real: ");
        double num3 = input.nextDouble();

        double resultadoA = (2 * num1) * (num2 / 2.0);
        double resultadoB = (3 * num1) + num3;
        double resultadoC = Math.pow(num3, 3);

        System.out.println("Resultados:");
        System.out.println("a) Produto do dobro do primeiro com metade do segundo: " + resultadoA);
        System.out.println("b) Soma do triplo do primeiro com o terceiro: " + resultadoB);
        System.out.println("c) Terceiro número elevado ao cubo: " + resultadoC);


        input.close();
    }
}
