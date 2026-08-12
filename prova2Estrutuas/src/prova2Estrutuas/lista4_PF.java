package prova2Estrutuas;
/*Faça um programa que testa se duas filas são ou não 
 * iguais.  Ao final da execução, as duas filas devem 
 * estar no mesmo estado em que estavam no início.*/
public class lista4_PF {
	public static void main(String[] args) {
		FilaLSEInt f1 = new FilaLSEInt();
		FilaLSEInt f2= new FilaLSEInt();
		preencher(f1);
		preencher2(f2);
		System.out.println("Fila 1:");
		imprimir(f1);
		System.out.println();
		System.out.println("Fila 2:");
		imprimir(f2);
		System.out.println();
		System.out.println("Comparar as filas");
		if(comparar(f1,f2)) {
			System.out.println("Filas são iguais");
		} else {
		System.out.println("Filas são diferentes");
		}
	}
	
	public static void preencher(FilaLSEInt f1) {
		for(int i=0; i<5; i++) {
			f1.enqueue(i);
		}
	}
	public static void preencher2(FilaLSEInt f2) {
		for(int i=0; i<5; i++) {
			f2.enqueue(i+1);
		}
	}
	
	public static void imprimir(FilaLSEInt f1) {
		NoInt aux=f1.peek();
		while(aux!=null) {
		System.out.print(aux.getValor()+ "| ");
		aux=aux.getProx();
		}
	}
	
	public static boolean comparar(FilaLSEInt f1, FilaLSEInt f2) {
		if(f1.size()!=f2.size()) {
			return false;
		}
		FilaLSEInt aux1=new FilaLSEInt();
		FilaLSEInt aux2=new FilaLSEInt();
		boolean iguais=true;
		while(f1.size()!=0) {
			int num1=f1.dequeue().getValor();
			int num2=f2.dequeue().getValor();
			if(num1!=num2) {
				iguais=false;
			}
			aux1.enqueue(num1);
			aux2.enqueue(num2);
		}
		while(aux1.size()!=0) {
			f1.enqueue(aux1.dequeue().getValor());
			f2.enqueue(aux2.dequeue().getValor());
		}
		return iguais;
	}
	
}
