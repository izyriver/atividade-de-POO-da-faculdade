//7. Faça um Programa que calcule e mostre a área de um quadrado.

import java.util.Scanner;

public class AreaDoQuadrado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Insira o lado do quadrado:");
        int lado = scanner.nextInt();

        int area = lado * lado;

        System.out.println("A área do quadrado é: " + area);

        scanner.close();
    }
}
