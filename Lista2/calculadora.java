/*Faça um algoritmo que leia dois números inteiros e mostre um menu com quatro operações (+, -, *, /) para o 
usuário escolher. Imprima o resultado da opção escolhida. Caso o usuário digite uma opção inválida, mostrar 
mensagem de erro. (utilize a estrutura ESCOLHA) */

import java.util.Scanner;

public class calculadora {
    public static void main(String[] args) {
        Scanner entrada= new Scanner(System.in);
        int num1, num2, opcao;
        double resultado=0;

        System.out.println("Digite o primeiro número: ");
        num1=entrada.nextInt();
        System.out.println("Digite o segundo número: ");
        num2=entrada.nextInt();

        System.out.println("Escolha a operação que deseja");
        System.out.println("1 - Adição (+)");
        System.out.println("2 - Subtração (-)");
        System.out.println("3 - Multiplicação (*)");
        System.out.println("4 - Divisão (/)");
        opcao=entrada.nextInt();

        switch(opcao) {
            case 1:
                resultado=num1+num2;
                break;
            case 2:
                resultado=num1-num2;
                break;
            case 3:
                resultado=num1*num2;
                break;
            case 4:
                if(num2!=0) {
                    resultado=num1/num2;
                } else {
                    System.out.println("Erro: Divisão por zero não é permitida.");
                }
                break;
            default:
                System.out.println("Opção inválida.");
        }

        if(opcao>=1 && opcao<=4) {
            System.out.println("Resultado: " + resultado);
        }
    }
}