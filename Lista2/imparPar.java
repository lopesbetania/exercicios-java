/* Faça um algoritmo que leia um número inteiro e verifique se ele é par ou ímpar. Imprima uma mensagem 
correspondente ao resultado. Se o número for zero, imprima: “o valor é zero”. */

import java.util.Scanner;

public class imparPar{
       public static void main(String[] args) {
        int numero;

        Scanner entrada=new Scanner(System.in);
        System.out.println("Digite um número inteiro: ");
        numero=entrada.nextInt();

        if(numero==0){
            System.out.println("O valor é zero");
        }else if(numero%2==0){
            System.out.println("O número é par");
        }else{
            System.out.println("O número é ímpar");
        }
        entrada.close();
    }
}