//13.João Papo-de-Pescador, homem de bem, comprou um microcomputador para controlar o
//rendimento diário de seu trabalho. Toda vez que ele traz um peso de peixes maior que o
//estabelecido pelo regulamento de pesca do estado de São Paulo (50 quilos) deve pagar
//uma multa de R$ 4,00 por quilo excedente. João precisa que você faça um programa
//que leia a variável peso (peso de peixes) e verifique se há excesso. Se houver, gravar na
//variável excesso e na variável multa o valor da multa que João deverá pagar. Caso
//contrário mostrar tais variáveis com o conteúdo ZERO OU NEGATIVO.

import java.util.Scanner;

public class Joao {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Limite permitido
        final double LIMITE = 50.0;
        final double MULTA_POR_QUILO = 4.0;

        // Entrada do peso
        System.out.print("Digite o peso de peixes (em quilos): ");
        double peso = scanner.nextDouble();

        double excesso = 0.0;
        double multa = 0.0;

        // Verifica se há excesso
        if (peso > LIMITE) {
            excesso = peso - LIMITE;
            multa = excesso * MULTA_POR_QUILO;
        }

        // Saída dos resultados
        System.out.println("Excesso: " + excesso + " kg");
        System.out.println("Multa a pagar: R$ " + multa);

        scanner.close();
    }
}
