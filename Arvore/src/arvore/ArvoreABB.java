package arvore;

public class ArvoreABB {
	private int quant;
	private NoArv raiz;
	
	public ArvoreABB() {
		this.quant = 0;
		this.raiz = null;
	}
	
	public int getQuant () {
		return this.quant;
	}
	
	public boolean isEmpty() {
		if (this.quant==0) {
			return true;
		}
		return false;
	}
	
	// o metodo publico so faz a chamada do metodo privado
	// passando como primeiro no a raiz da arvore
	// por questao de seguranca
	public NoArv search (int num) {
		return search (num, this.raiz);
	}
	
	// search (numero) => procura o número na árvore e retorna null se não achar
	// ou retorna o nó, se achar.
	private NoArv search (int num, NoArv no) {
		if (no == null) {
			return null;
		}
		if (num == no.getValor()) {
			return no;
		}
		if (num > no.getValor()) {
			return search (num, no.getDir());
		}
		return search (num, no.getEsq());
	}
	
	public boolean add (int num) {
		if (search(num) != null) {
			return false;
		}
		this.raiz = add(num, this.raiz);
		return true;
	}

	private NoArv add (int num, NoArv no) {
		NoArv novo;
		if (no == null) {
			novo = new NoArv(num);
			this.quant++;
			return novo;
		}
		if (num > no.getValor()) {
			novo = add(num, no.getDir()); 
			no.setDir(novo);
		} else {
			novo = add (num, no.getEsq());
			no.setEsq(novo);
		}
		return no;
	}
	
	public boolean remove (int num) { 
		if (remove(num, this.raiz) == null) {
			return false;
		}
		return true;
	}
	
	private NoArv remove (int num, NoArv no) {
		NoArv novo;
		if (no == null) {
			return null;
		}
		if (num > no.getValor()) {
			novo = remove(num, no.getDir());
			no.setDir(novo);
		} else if (num < no.getValor()) {
			novo = remove(num, no.getEsq());
			no.setEsq(novo);
		} else if (no.getDir() == null) {
			return no.getEsq();
		} else if (no.getEsq()== null){
			return no.getDir();
		} else {
			// nó tem dois filhos. Busco o maior da subárvore à esquerda
			novo = maiorEsq(no, no.getEsq());
			no.setEsq(novo);
		}
		return no;
	}
	
	private NoArv maiorEsq (NoArv no, NoArv maior) {
		/*
		 * andar para a direita o maximo possivel, procurando o maior
		 * da esquerda.
		 */
		NoArv novo;
		if (maior.getDir()!= null) {
			novo = maiorEsq(no, maior.getDir());
			maior.setDir(novo);
		} else {
			no.setValor(maior.getValor());
			maior = maior.getEsq();
		}
		return maior;
	}
	
	public ListaContigua caminhamentoInOrdem () {
		ListaContigua vetor = new ListaContigua(this.quant);
		return caminhamentoInOrdem (this.raiz, vetor);
	}
	
	private ListaContigua caminhamentoInOrdem (NoArv no, 
			ListaContigua vetor) {
		if (no != null) {
			caminhamentoInOrdem(no.getEsq(), vetor);
			vetor.add(no.getValor());
			caminhamentoInOrdem(no.getDir(), vetor);
		}
		return vetor;		
	}
	
	public ListaContigua caminhamentoPreOrdem () {
		ListaContigua vetor = new ListaContigua(this.quant);
		return caminhamentoPreOrdem (this.raiz, vetor);
	}
	
	private ListaContigua caminhamentoPreOrdem (NoArv no, 
			ListaContigua vetor) {
		if (no != null) {
			vetor.add(no.getValor());
			caminhamentoPreOrdem(no.getEsq(), vetor);
			caminhamentoPreOrdem(no.getDir(), vetor);
		}
		return vetor;		
	}
	
	public ListaContigua caminhamentoPosOrdem () {
		ListaContigua vetor = new ListaContigua(this.quant);
		return caminhamentoPosOrdem (this.raiz, vetor);
	}
	
	private ListaContigua caminhamentoPosOrdem (NoArv no, 
			ListaContigua vetor) {
		if (no != null) {
			caminhamentoPosOrdem(no.getEsq(), vetor);
			caminhamentoPosOrdem(no.getDir(), vetor);
			vetor.add(no.getValor());
		}
		return vetor;		
	}
	

	public ArvoreABB balancear () {
		ArvoreABB aux = new ArvoreABB();
		ListaContigua vetor = caminhamentoInOrdem();
		balancear (vetor, aux, 0, vetor.size()-1);
		return aux;

	}
	private void balancear (ListaContigua vetor, ArvoreABB aux, 
			int inicio, int fim) {
		int meio;
		if (inicio <= fim) {
			meio = (inicio+fim)/2;
			aux.add(vetor.get(meio));
			// balancear a parte esquerda do vetor
			balancear (vetor, aux, inicio, meio-1);
			// balancear a parte direita do vetor
			balancear(vetor, aux, meio+1, fim);
		}
	}
	
	
	public int soma() {
			return soma(this.raiz);
	}
	
	private int soma(NoArv no) {
		if(no==null) {
			return 0;
			}
		int somaEsq = soma(no.getEsq());
	    int somaDir = soma(no.getDir());

	    return no.getValor() + somaEsq + somaDir;
	}
	
	
	public int maior( ) {
		if(isEmpty()) {
			return 0;
		}
		return maior(this.raiz);
	}

	private int maior (NoArv no) {
		if (no.getDir()== null) {
			return no.getValor();
		} 
		return maior(no.getDir());
	}
	
		
	
	
	
}
