/* Crie uma função que receba como parâmetro um vetor de números inteiros e retorne o valor 
máximo contido no vetor. */

import java.util.Scanner;
public class Maximo {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int vet[];
        int tamanho;
        System.out.print("Digite o tamanho do vetor: ");
        tamanho = ler.nextInt();
        vet = new int[tamanho];
        for(int i=0; i<vet.length; i++) {
            System.out.println("Digite um valor "); 
            vet[i]=ler.nextInt();
            
        }

        System.out.println("O valor máximo do vetor é: " + maximo(vet));
        ler.close();
    }
    public static int maximo(int vetor[]) {
        int maximo=vetor[0];
        for(int i=0; i<vetor.length; i++) {
            if(vetor[i]>maximo) {
                maximo=vetor[i];
            }
        }
        return maximo;
    }
}