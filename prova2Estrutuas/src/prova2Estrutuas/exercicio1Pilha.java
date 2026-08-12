package prova2Estrutuas;
	
/*1 - Faça um programa, usando a pilha do item acima, 
 * para converter um número da base 10 para a base 2.

Resposta: 

 */

import java.util.Scanner;
public class exercicio1Pilha {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int num;
		//Pilha auxiliar= new Pilha();
		PilhaLSEInt pilha= new PilhaLSEInt();
		
		System.out.println("Digite um numero para converter para binario: ");
		num=scan.nextInt();
		
		while(num!=0) {
			pilha.push(num%2);
			num=num/2;
		}
		
		while(pilha.size()!=0) {
			System.out.println(pilha.pop()+"  ");
		}
		
		
	}
	
}
