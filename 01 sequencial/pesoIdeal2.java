//12.Tendo como dado de entrada a altura, construa um algoritmo que calcule seu peso ideal,
//utilizando as seguintes fórmulas:
//Para homens: (72.7*h) - 58
//Para mulheres: (62.1*h) - 44.7 (h = altura)
 
import java.util.Scanner;

public class pesoIdeal2 {

    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);

        // Solicita a altura do usuário
        System.out.print("Digite sua altura (em metros): ");
        double altura = Scanner.nextDouble();

        // Solicita o sexo do usuário
        System.out.print("Digite seu sexo (M para masculino, F para feminino): ");
        char sexo = Scanner.next().toUpperCase().charAt(0);

        double pesoIdeal;

        // Calcula o peso ideal com base no sexo
        if (sexo == 'M') {
            pesoIdeal = (72.7 * altura) - 58;
        } else if (sexo == 'F') {
            pesoIdeal = (62.1 * altura) - 44.7;
        } else {
            System.out.println("Sexo inválido. Use 'M' para masculino ou 'F' para feminino.");
            Scanner.close();
            return;
        }

        // Exibe o resultado
        System.out.println("Seu peso ideal é:" + pesoIdeal);

        Scanner.close();
    }
}
