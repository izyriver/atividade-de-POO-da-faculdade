import java.util.Scanner;

public class raioDoCirculo {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Insira o raio do círculo:");

        int raio = scanner.nextInt();

        double area = (raio * raio) * 3.1415;

        System.out.println("A área do círculo é: " + area);

        scanner.close();
    }
}
