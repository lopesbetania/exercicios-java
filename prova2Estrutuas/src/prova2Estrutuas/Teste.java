package prova2Estrutuas;
import java.util.Scanner;


/*Faça um aplicativo para armazenar na fila vários valores inteiros
 *  (o programa deve parar de armazenar quando o usuário digitar 0 – 
 *  zero), depois o programa deve mostrar o valor que está no início 
 *  da fila, remover todos os elementos da fila e, em seguida, 
 *  mostrar na tela todos os elementos removidos.*/
public class Teste {
	
	public static void main (String[] args) {
		Scanner scan = new Scanner(System.in);
		FilaLSEInt fila = new FilaLSEInt();
		int valor;
		
		System.out.print("Digite os valores (0 para parar):");
		valor = scan.nextInt(); // Pede o primeiro valor
		while (valor != 0) {
		    fila.enqueue(valor); // CHAMA o método para guardar
		    valor = scan.nextInt(); // Pede o próximo valor
			}
		System.out.println("Primeiro: "+fila.peek());
		
		while(!fila.isEmpty()) {
			NoInt aux;
			aux=fila.dequeue();
			System.out.println("Removidos:");
			System.out.print(aux+" ");
		}
	}
	
}