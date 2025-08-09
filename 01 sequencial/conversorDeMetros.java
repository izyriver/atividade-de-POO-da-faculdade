//5. Faça um Programa que converta metros para centímetros.

import java.util.Scanner;

public class conversorDeMetros {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);  // Correção: nome do objeto em minúsculo (boa prática)

        System.out.println("Insira quantos metros:");

        int metros = scanner.nextInt();  // Correção: usar o objeto scanner para ler o valor

        int convertido = metros * 100;

        System.out.println("A quantidade " + metros + " metros em centímetros é: " + convertido + " cm");

        scanner.close();
    }
}

