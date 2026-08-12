package prova2Estrutuas;
import java.util.Scanner;
/*Faça um programa que leia 10 números inteiros e armazene-o em uma fila. Em
seguida, retire os valores maiores que 10 desta fila. Obs.: Você deve fazer pelo menos
dois métodos: Um para ler e enfileirar os números e outro para fazer a remoção dos
números maiores que 10.*/
public class lista2_PF {
	public static void main(String[] args) {
		FilaLSEInt fila=new FilaLSEInt();
		preenche(fila);
		System.out.println("Fila original:");
		imprimir(fila);
		System.out.println();
		System.out.println("Fila com menores do que 10");
		maioresDez(fila);
		imprimir(fila);
	}
	
	public static void preenche(FilaLSEInt fila) {
		Scanner scan= new Scanner(System.in);
		for(int i=1; i<=10; i++) {
			//System.out.println("Insira um numero:");
			//int num=scan.nextInt();
			//fila.enqueue(num);
			fila.enqueue(i*2);
		}
	}
	
	public static void imprimir(FilaLSEInt fila) {
		NoInt atual= fila.peek();
		while(atual!=null) {
			
			System.out.print(atual.getValor()+" | ");
			atual=atual.getProx();
		}
	}
	
	public static void maioresDez(FilaLSEInt fila) {
		FilaLSEInt auxiliar=new FilaLSEInt();
		while(fila.size()!=0) {
			int num=fila.dequeue().getValor();
			if(num<=10) {
				auxiliar.enqueue(num);
			}
		}
		while(auxiliar.size()!=0){
			int num=auxiliar.dequeue().getValor();
			fila.enqueue(num);
			}
	}
}
