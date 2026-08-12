/* Implemente uma função que receba como parâmetro um vetor de números inteiros e um
número inteiro N e retorne um novo vetor contendo apenas os valores maiores do que N*/

import java.util.Scanner;
public class MaiorQueN {
    public static void main(String[] args) {
        Scanner ler=new Scanner(System.in);
        System.out.println("Digite o tamanho do vetor: ");  
        int tamanho=ler.nextInt();
        int[] vetor=new int[tamanho];

        for(int i=0; i<tamanho; i++) {
	   System.out.println("Digite um valor para preencher o vetor: ");
	   vetor[i]=ler.nextInt();
    	}
	 
    	System.out.println("Informe o valor de comparação: ");
	    int n=ler.nextInt();

        int[] novoVetor=NovoVetor(vetor, n);   
        System.out.println("Vetor com valores maiores que " + n + ": ");
        for(int i=0; i<novoVetor.length; i++) {
            System.out.print(novoVetor[i] + " "); 
        }   
        ler.close();

    }

    public static int[] NovoVetor(int[] vetor, int n) {
        int cont=0;
        for(int i=0; i<vetor.length; i++) {
            if(vetor[i]>n) {
                cont++;
              }
        }
        int[] novoVetor=new int[cont];
        int j=0;
        for(int i=0; i<vetor.length; i++) {
            if(vetor[i]>n) {
              novoVetor[j]=vetor[i];
             j++;
            }
        }
        return novoVetor;
    } 
}     