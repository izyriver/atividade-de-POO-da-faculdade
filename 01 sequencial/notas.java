//4. Faça um Programa que peça as 4 notas bimestrais e mostre a média.

import java.util.Scanner;

public class notas {

    


public static void main(String[] args) {
    Scanner Scanner = new Scanner(System.in);

    System.out.println( "insira a primeira nota por favor");
    int nota1 = Scanner.nextInt();

    System.out.println( "insira a segunda nota por favor");
    int nota2 = Scanner.nextInt();

    System.out.println("insira a terceira nota por favor");
    int nota3 = Scanner.nextInt();

    System.out.println("insira a quarta nota por favor");
    int nota4 = Scanner.nextInt();

    int media = (nota1 + nota2 + nota3 + nota4)/4;

    System.out.println("a média é de: " + media);

    Scanner.close();


}

}