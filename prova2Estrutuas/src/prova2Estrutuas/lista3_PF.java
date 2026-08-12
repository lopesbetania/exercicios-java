package prova2Estrutuas;
/*Faça um programa que testa se duas pilhas são ou não iguais. 
 * Ao final da execução, as duas pilhas devem estar no mesmo estado em que estavam no início.*/

import java.util.Scanner;

public class lista3_PF {
	public static void main(String[] args) {
	PilhaLSEInt pilha1= new PilhaLSEInt();
	PilhaLSEInt pilha2= new PilhaLSEInt();
	preencher(pilha1);
	preencher2(pilha2);
	System.out.println("Pilha 1:");
	imprime(pilha1);

	System.out.println();

	System.out.println("Pilha 2: ");
	imprime(pilha2);
	System.out.println();
	
	if(comparar(pilha1,pilha2)) {
		System.out.println("As pilhas são iguais!");
	} else {

		System.out.println("As pilhas são diferentes");
	}
	
	}
	
	public static void preencher(PilhaLSEInt pilha1) {
		for(int i=0; i<10;i++) {
			pilha1.push(i+1);
			}
	}
	public static void preencher2(PilhaLSEInt pilha2) {
		for(int i=0; i<10;i++) {
			pilha2.push(i);
			}
	}
	
	public static void imprime(PilhaLSEInt pilha1) {
		NoInt aux=pilha1.top();
		while(aux!=null) {
			System.out.print(aux.getValor() +" ");
			aux=aux.getProx();
		}
	}
	
	//comparar pilhas 
	public static boolean comparar(PilhaLSEInt pilha1, PilhaLSEInt pilha2) {
		
		if(pilha1.size()!=pilha2.size()) {
			return false;
		} 
		PilhaLSEInt auxiliar1= new PilhaLSEInt();
		PilhaLSEInt auxiliar2= new PilhaLSEInt();
		boolean iguais=true;
		while(pilha1.size()!=0) {
			int num1=pilha1.pop().getValor();
			int num2=pilha2.pop().getValor();
			if(num1!=num2) {
				iguais=false;
			}
			auxiliar1.push(num1);
			auxiliar2.push(num2);
		}
		
		while(auxiliar1.size()!=0) {
			pilha1.push(auxiliar1.pop().getValor());
			pilha2.push(auxiliar2.pop().getValor());
		}
		return iguais;
		
	}

}
