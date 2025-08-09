//9. Faça um Programa que peça a temperatura em graus Farenheit, transforme e mostre a
//temperatura em graus Celsius.
//C = (5 * (F-32) / 9) / C = (F – 32) / 1,8

import java.util.Scanner;

public class temperatura {
    public static void main(String[] args) {

        System.out.println("Insira a temperatura em Fahrenheit:");

        Scanner scanner = new Scanner(System.in);  // Correção aqui

        int fahrenheit = scanner.nextInt();        // Correção aqui

        int celsius = (5 * (fahrenheit - 32) / 9);

        System.out.println("A temperatura " + fahrenheit + "°F em Celsius é: " + celsius + "°C");

        scanner.close();  // Correção aqui

    }
}
