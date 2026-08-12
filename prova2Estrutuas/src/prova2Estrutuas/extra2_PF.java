package prova2Estrutuas;

public class extra2_PF {

	public static void main(String[] args) {
		FilaLSEInt f1=new FilaLSEInt();
		PilhaLSEInt pares= new PilhaLSEInt();
		System.out.println("Fila");
		preenche(f1);
		imprime(f1);
		System.out.println();
		System.out.println("Pila:");
		pilhaPar(f1, pares);
		imprimePar(pares);
	}
	
	public static void preenche(FilaLSEInt f1) {
		for(int i=0; i<10;i++) {
			f1.enqueue(i*1);
		}
	}
	
	public static void imprime(FilaLSEInt f1) {
		NoInt aux=f1.peek();
		while(aux!=null) {
			System.out.print(aux.getValor()+" | ");
			aux=aux.getProx();
		}
	}
	
	public static void pilhaPar(FilaLSEInt f1, PilhaLSEInt pares) {
		FilaLSEInt auxiliar=new FilaLSEInt();
		NoInt aux=f1.peek();
		int num=aux.getValor();
		while(f1.size()!=0) {
			if(num%2 ==0) {
				pares.push(aux.getValor());
			}
			auxiliar.enqueue(num);
			aux=aux.getProx();
			
			while(auxiliar.size()!=0) {
				f1.enqueue(auxiliar.dequeue().getValor());
			}
			
		}
	}
	public static void imprimePar(PilhaLSEInt pares) {
		NoInt aux=pares.top();
		while(aux!=null) {
			System.out.print(aux.getValor()+"  ");
			aux=aux.getProx();
		}
	}
	
	

}
