/*  Leia três números e imprima o maior deles. Não é necessário verificar se os números são iguais.*/

import  java.util.Scanner;
public class MaiorNumero {
    public static void main(String[] args) {
        double num1, num2, num3;

        Scanner entrada= new Scanner(System.in);
        System.out.println("Digite o primeiro número:");
        num1 = entrada.nextDouble();
        System.out.println("Digite o segundo número:");
        num2 = entrada.nextDouble();
        System.out.println("Digite o terceiro número:");
        num3 = entrada.nextDouble();

    Double maior = Math.max(num1, Math.max(num2, num3));
    System.out.println("O maior número é: " + maior);
    entrada.close();
    }
}