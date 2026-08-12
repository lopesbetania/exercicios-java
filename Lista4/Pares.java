/*Crie uma função que receba como parâmetro um vetor de números inteiros e retorne um 
novo vetor contendo apenas os valores pares do vetor original. */

import java.util.Scanner;

public class Pares{
    public static void main(String[] args){

        Scanner ler=new Scanner(System.in);
        int vet[];
        int tamanho;
        System.out.print("Digite o tamanho do vetor: ");
        tamanho = ler.nextInt();

        vet = new int[tamanho];
        for(int i=0; i<vet.length; i++) {
            System.out.println("Digite um valor: "); 
            vet[i] = ler.nextInt();
        }
        System.out.println("Os valores pares do vetor são: "+ encontraPares(vet));
        ler.close();

    }

    public static String encontraPares(int vetor[]) {
        String pares = "";
        for(int i=0; i<vetor.length; i++) {
            if(vetor[i] % 2 == 0) {
                pares += " " + vetor[i];
            }
        }
        return pares;
    }   
}