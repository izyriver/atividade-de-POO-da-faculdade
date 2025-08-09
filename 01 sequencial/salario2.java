//14.Faça um Programa que pergunte quanto você ganha por hora e o número de horas
//trabalhadas no mês. Calcule e mostre o total do seu salário no referido mês, sabendo-se
//que são descontados 11% para o Imposto de Renda, 8% para o INSS e 5% para o
//sindicato, faça um programa que nos dê:
//a. salário bruto.
//b. quanto pagou ao INSS.
//c. quanto pagou ao sindicato.
//d. o salário líquido.
//e. calcule os descontos e o salário líquido, conforme a tabela abaixo:
//f. + Salário Bruto : R$
//g. - IR (11%) : R$
//h. - INSS (8%) : R$
//i. - Sindicato ( 5%) : R$
//j. = Salário Liquido : R$
//Obs.: Salário Bruto - Descontos = Salário Líquido.

import java.util.Scanner;

public class salario2 {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Informe quanto você ganha por hora: R$ ");
        double valorHora = Scanner.nextDouble();

        System.out.print("Informe o número de horas trabalhadas no mês: ");
        double horasTrabalhadas = Scanner.nextDouble();

        // Cálculos
        double salarioBruto = valorHora * horasTrabalhadas;
        double descontoIR = salarioBruto * 0.11;
        double descontoINSS = salarioBruto * 0.08;
        double descontoSindicato = salarioBruto * 0.05;
        double totalDescontos = descontoIR + descontoINSS + descontoSindicato;
        double salarioLiquido = salarioBruto - totalDescontos;

        // Exibição dos resultados
        System.out.println("exibição do salário");
        System.out.printf("o salário bruto é de:" + salarioBruto);
        System.out.printf("o salário com desconto é de:" + descontoIR);
        System.out.printf("o salário com o desconto do INSS é de:" + descontoINSS);
        System.out.printf("o salário com o desconto do sindicato é de:" + descontoSindicato);
        System.out.printf("o salário liquido é de:" + salarioLiquido);

        Scanner.close();
    }
}
