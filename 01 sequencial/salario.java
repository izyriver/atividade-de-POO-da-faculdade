//8. Faça um Programa que pergunte quanto você ganha por hora e o número de horas
//trabalhadas no mês. Calcule e mostre o total do seu salário no referido mês

import java.util.Scanner;

public class salario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Insira o quanto você ganha por hora:");
        int valorPorHora = scanner.nextInt();

        System.out.println("Insira quantas horas você trabalhou esse mês:");
        int horasTrabalhadas = scanner.nextInt();

        int totalSalario = valorPorHora * horasTrabalhadas;

        System.out.println("O seu salário é de: " + totalSalario);

        scanner.close();
    }
}
