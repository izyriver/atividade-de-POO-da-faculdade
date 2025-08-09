//15.Faça um programa para uma loja de tintas. O programa deverá pedir o tamanho em
//metros quadrados da área a ser pintada. Considere que a cobertura da tinta é de 1 litro
//para cada 3 metros quadrados e que a tinta é vendida em latas de 18 litros, que custam
//R$ 80,00. Informe ao usuário a quantidades de latas de tinta a serem compradas e o
//preço total.

import java.util.Scanner;

public class lojaTintas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada: tamanho da área em m²
        System.out.print("Informe o tamanho da área a ser pintada (em metros quadrados): ");
        double area = scanner.nextDouble();

        // Cálculos
        double litrosNecessarios = area / 3.0;
        int latas = (int) Math.ceil(litrosNecessarios / 18.0);
        double precoTotal = latas * 80.0;

        // Saída
        System.out.println("Quantidade de latas de tinta a serem compradas: " + latas);
        System.out.printf("Preço total" + precoTotal);

        scanner.close();
    }
}
