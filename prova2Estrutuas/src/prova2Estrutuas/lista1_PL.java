package prova2Estrutuas;

/*Faça um programa que leia 10 números inteiros e armazene-o em uma pilha. Em
seguida, retire os valores maiores que 10 desta pilha. Obs.: Você deve fazer pelo menos
dois métodos: Um para ler e empilhar os números e outro para fazer a remoção dos
números maiores que 10*/
import java.util.Scanner;

public class lista1_PL {
	
	public static void main(String[] args) {
		PilhaLSEInt pilha=new PilhaLSEInt();
		insere(pilha);
		System.out.println("Pilha original");
		imprime(pilha);
		System.out.println();
		System.out.println("Pilha sem maiores que 10");
		maioresDez(pilha);
		imprime(pilha);
	}
	
	
	public static void insere(PilhaLSEInt pilha) {
		Scanner scan=new Scanner(System.in);
		for(int i=0; i<10; i++) {
		System.out.println("Insira um numero inteiro: ");
		int num=scan.nextInt();
		pilha.push(num);
		}		
	}
	
	public static void imprime(PilhaLSEInt pilha) {
		NoInt aux=pilha.top();
		while(aux!=null) {
			System.out.print(aux.getValor() +" ");
			aux=aux.getProx();
		}
	}
	
	public static void maioresDez(PilhaLSEInt pilha) {
		PilhaLSEInt aux= new PilhaLSEInt();
				
		while(pilha.size()!=0) {
			int num= pilha.pop().getValor();
			if(num<=10) {
				aux.push(num);
			}
		}
		while(aux.size()!=0) {
				pilha.push(aux.pop().getValor());
			}
		}
	

}
