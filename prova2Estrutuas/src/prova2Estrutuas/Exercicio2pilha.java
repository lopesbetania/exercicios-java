package prova2Estrutuas;

public class Exercicio2pilha {
	
	public static void main(String[] args) {

		PilhaLSEInt pilha1= new PilhaLSEInt();
		preenche(pilha1);
		System.out.println("Pilha inicial:");
		imprimir(pilha1);
		System.out.println();
		
		FilaLSEInt fila = new FilaLSEInt();
	    PilhaLSEInt pilhaImpar = new PilhaLSEInt();
	    
	    filaPares(pilha1, fila, pilhaImpar);
	    System.out.println("Fila pares: ");
	    imprimirFila(fila);
	    System.out.println();
	    System.out.println("Pilha de Ímpares");
	    imprimir(pilhaImpar);
	}
	
	public static void preenche(PilhaLSEInt pilha1) {
		for(int i=1; i<=6; i++) {
			pilha1.push(i);
		}
	}
	
	
	
	public static void imprimir(PilhaLSEInt pilha1) {
		NoInt atual= pilha1.top();
		while(atual!=null) {
			
			System.out.print(" "+atual.getValor());
			atual=atual.getProx();
		}
	}
	
	public static void imprimirFila(FilaLSEInt fila) {
		NoInt atual= fila.peek();
		while(atual!=null) {
			
			System.out.print(" "+atual.getValor());
			atual=atual.getProx();
		}
	}
	
	public static void filaPares(PilhaLSEInt pilha1, FilaLSEInt fila,PilhaLSEInt pilhaImpar) {

		int num;
		while(pilha1.size()!=0) {
			num = pilha1.pop().getValor();
			
			if(num%2==0) {
				fila.enqueue(num);
			} else {
				pilhaImpar.push(num);
			}
		}
		
		
	}
	
}