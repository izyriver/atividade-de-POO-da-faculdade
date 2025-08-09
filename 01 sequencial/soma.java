
//3. Faça um Programa que peça dois números e imprima a soma.

import java.util.Scanner;

public class soma {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Insira um número");
        int num1 = scanner.nextInt();
        System.out.print("Por favor, informe um número: ");
        int num2 = scanner.nextInt();

        int somar = num1 + num2;

        // Exibe a mensagem com o número informado
        System.out.println("A soma dos dois números é: " + somar);

        // Fecha o scanner
        scanner.close();
    }

}
