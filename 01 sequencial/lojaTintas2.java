//16.Faça um Programa para uma loja de tintas. O programa deverá pedir o tamanho em
//metros quadrados da área a ser pintada. Considere que a cobertura da tinta é de 1 litro
//para cada 6 metros quadrados e que a tinta é vendida em latas de 18 litros, que custam
//R$ 80,00 ou em galões de 3,6 litros, que custam R$ 25,00.
//o Informe ao usuário as quantidades de tinta a serem compradas e os respectivos
//preços em 2 situações:
//o comprar apenas latas de 18 litros;
//o comprar apenas galões de 3,6 litros;

import java.util.Scanner;
import java.lang.Math;

public class lojaTintas2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada do usuário
        System.out.print("Digite o tamanho da área a ser pintada em metros quadrados: ");
        double area = scanner.nextDouble();

        // Calculando a quantidade de tinta necessária (em litros)
        double litrosNecessarios = area / 6.0;

        // Situação 1: Apenas latas de 18 litros
        int latas18L = (int) Math.ceil(litrosNecessarios / 18.0);
        double precoLatas18L = latas18L * 80.0;

        // Situação 2: Apenas galões de 3,6 litros
        int galoes36L = (int) Math.ceil(litrosNecessarios / 3.6);
        double precoGaloes36L = galoes36L * 25.0;

        // Saída
        System.out.println("Opções de Compra");
        System.out.println("1. Apenas latas de 18 litros:");
        System.out.println("   Quantidade: " + latas18L + " lata(s)");
        System.out.printf("Preço total: " + precoLatas18L);

        System.out.println("2. Apenas galões de 3,6 litros:");
        System.out.println("   Quantidade: " + galoes36L + " galão(ões)");
        System.out.println("Preço total: " + precoGaloes36L);

        scanner.close();
    }
}
