package prova2Estrutuas;
/* Faça um programa que, através de métodos preencha uma pilha, da classe PilhaLSEInt;
pegue os elementos da pilha e coloque os pares em uma fila, da classe FilaLSEInt e os
ímpares em outra pilha.*/
public class extra_PF {
	public static void main(String[] args) {
		PilhaLSEInt p1= new PilhaLSEInt();
		PilhaLSEInt p2= new PilhaLSEInt();
		preencher(p1);
		
		System.out.println("Pilha original: ");
		imprimir(p1);
		System.out.println();
		
		FilaLSEInt filaPares=new FilaLSEInt();
		System.out.println("FilaPares: ");
		filaPares(p1,filaPares, p2);
		impPares(filaPares);

		System.out.println();
		System.out.println("Pilha impares: ");
		imprime(p2);
		
		System.out.println();
		System.out.println("Pilha original: ");
		imprimir(p1);
		
	}
	
	public static void preencher(PilhaLSEInt p1) {
		for(int i=0; i<10; i++) {
		p1.push(i+3);
		}
	}
	
	public static void imprimir(PilhaLSEInt p1) {
		NoInt num=p1.top();
		while(num!=null) {
			System.out.print(num.getValor()+" | ");
			num=num.getProx();
		}
	}
	
	public static void imprime(PilhaLSEInt p2) {
		NoInt num=p2.top();
		while(num!=null) {
			System.out.print(num.getValor()+" | ");
			num=num.getProx();
		}
	}
	
	public static void impPares(FilaLSEInt filaPares) {
		NoInt aux=filaPares.peek();
		while(aux!=null) {
			System.out.print(aux.getValor()+" | ");
			aux=aux.getProx();
		}
	}
	
	public static void filaPares(PilhaLSEInt p1, FilaLSEInt filaPares, PilhaLSEInt p2){
		PilhaLSEInt auxiliar=new PilhaLSEInt();
		while(p1.size()!=0) {
			auxiliar.push(p1.pop().getValor());
			int num=auxiliar.top().getValor();
			if(num%2==0) {
				filaPares.enqueue(num);
			} 
		}
		
		while(auxiliar.size()!=0) {
			p1.push(auxiliar.pop().getValor());
			int num=p1.top().getValor();
			if(num%2!=0) {
				p2.push(num);
			}
			p1.pop();
		}
		
	}

}
