import java.util.Scanner;

public class pesoIdeal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Criando o Scanner

        System.out.println("Insira a sua altura em metros:");

        double altura = scanner.nextDouble(); // Usando o scanner corretamente

        double peso = (72.7 * altura) - 58;

        System.out.println("O seu peso ideal é: " + peso);

        scanner.close(); // Fechando o scanner corretamente
    }
}
