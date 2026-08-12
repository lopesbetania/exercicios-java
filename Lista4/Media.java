/* Implemente uma função que receba como parâmetro uma matriz de números inteiros e 
retorne o valor médio de todos os elementos contidos na matriz. */

import java.util.Scanner;
public class Media {
    public static void main(String[] args){
        Scanner ler=new Scanner(System.in);
        int matriz[][];
        int m, n;
     System.out.println("Digite o número de linhas da matriz: ");
     m= ler.nextInt();
     System.out.println("Digite o número de colunas da matriz: ");
     n=ler.nextInt();
     matriz=new int[m][n];

     for(int i=0; i<m; i++) {
        for(int j=0; j<n; j++) {
            System.out.println("Digite o elemento da posição ["+i+"]["+j+"]: ");
            matriz[i][j]=ler.nextInt();
        }
     }
     System.out.println("Os elementos da matriz são: ");
     for(int i=0; i<m; i++) {
        for(int j=0; j<n; j++) {
            System.out.print(" "+ matriz[i][j]);
            } 
        System.out.println(" ");
     }
     double resultado; 
    
         resultado=calcularMedia(matriz);
        System.out.println("A média dos elementos da matriz é: " + resultado);  

        ler.close();
    }

    public static double calcularMedia(int matriz[][]) {
        double soma =0;
        int contador=0;
       for(int i=0; i<matriz.length; i++) {
        for(int j=0; j<matriz[i].length; j++) {
            soma+=matriz[i][j];
            contador++;
        }
       }
       if(contador!=0){
         return soma/contador;
       } 
       else {
        return 0;
       }
    }
}