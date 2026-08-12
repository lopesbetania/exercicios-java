package arvore;

public class Main {

	public static void main(String[] args) {
		ArvoreABB arv = new ArvoreABB();
		int soma=0;
		int maior=0;
		//System.out.println("Preencheu");
		preencher(arv);
		System.out.println("Quantidade de elementos inseridos: "+ arv.getQuant());
		System.out.println("Elementos ordenados: ");
		imprimirOrdenados(arv);
			
		System.out.println("Elementos Pre Ordem");
		imprimirPreOrdem(arv);
		
		System.out.println("Elementos Pos Ordem");
		imprimirPosOrdem(arv);
		System.out.println();
		
		System.out.println("Soma dos elementos: "+arv.soma());
		
		System.out.println("O maior elemento é: "+ arv.maior());
		System.out.println();
		
		ArvoreABB arvPar = new ArvoreABB();
		ArvoreABB arvImpar = new ArvoreABB();
		
		separar(arv, arvPar, arvImpar);
		
		System.out.println("Arvore Pares (ordenados): ");
		imprimirOrdenados(arvPar);
		
		System.out.println("Arvore Impares (ordenados): ");
		imprimirOrdenados(arvImpar);
	}
	
	public static void preencher(ArvoreABB arv) {
		
		int i=0;
		while(i<20) {	
			if(arv.add((int)(Math.random()*50))) {
				i++;
				}
			}
	}
	
	public static void imprimirOrdenados(ArvoreABB arv) {
		System.out.println(arv.caminhamentoInOrdem());
	}
	
	public static void imprimirPreOrdem(ArvoreABB arv) {
		System.out.println(arv.caminhamentoPreOrdem());
	}
	
	public static void imprimirPosOrdem(ArvoreABB arv) {
		System.out.println(arv.caminhamentoPosOrdem());
	}
	
	public static void separar(ArvoreABB arv,ArvoreABB arvPar, ArvoreABB arvImpar) {
		ListaContigua aux= new ListaContigua();
		aux=arv.caminhamentoInOrdem();
		for(int i=0;i<aux.size();i++) {
			int num= aux.get(i);
			if(num%2==0) {
				arvPar.add(num);
			}else {
				arvImpar.add(num);
		}
		}
		
	} 
	

}
