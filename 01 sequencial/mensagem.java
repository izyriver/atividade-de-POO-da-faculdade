//2. Faça um Programa que peça um número e então mostre a mensagem O número
//informado foi [número].


import java.util.Scanner;

public class mensagem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Insira um número");

        int numero = scanner.nextInt();

        // Exibe a mensagem com o número informado
        System.out.println("O número informado foi " + numero + ".");

        // Fecha o scanner
        scanner.close();
    }
}


