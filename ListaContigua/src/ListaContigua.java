package lista1;

public class ListaContigua {
	// atributos
	private Integer[] vetor;
	private int quant;

	// METODOS
	public ListaContigua (int tam) {
		this.vetor = new Integer[tam];
		this.quant = 0;
	}
	
	public ListaContigua () {
		this.vetor = new Integer[10];
		this.quant = 0;
	}

	public int size() {
		return quant;
	}

	public boolean isEmpty () {
		if (quant == 0) {
			return true;
		}
		return false;
	}

	public boolean isFull () {
		if (quant == this.vetor.length) {
			return true;
		}
		return false;
	}

	public Integer get (int posicao) {
		if (posicao<0 || posicao>=quant) {
			return null;
		}
		return this.vetor[posicao];
	}

	private Integer[] increase() {
		Integer[] vetorNovo = new Integer[quant*2];
		
		for (int i=0; i<quant; i++) {
			vetorNovo[i] = this.vetor[i];
		}
		return vetorNovo;
	}
	
	public void add (Integer num) {
		if (this.isFull()) {
			this.vetor = increase();
		}
		this.vetor[quant] = num;
		quant++;
	}

	public boolean add (Integer num, int posicao) {
		if (posicao<0 || posicao>quant) {
			return false;
		} else {
			if (this.isFull()) {
				this.vetor = increase();
			}
			for (int i=quant-1; i>=posicao; i--) {
				this.vetor[i+1] = this.vetor[i];
			}
			this.vetor[posicao] = num;
			this.quant++;
			return true;
		}
	}
	
	public boolean addFirst (Integer num) {
		return add (num, 0);
	}
	
	public Integer remove (int posicao) {
		int aux;
		
		if (posicao<0 || posicao>=quant) {
			return null;
		} else {
			aux = this.vetor[posicao];
			for (int i=posicao+1; i<quant; i++) {
				this.vetor[i-1] = this.vetor[i];
			}
			quant--;
			this.vetor[quant] = null;
			return aux;
		}
	}
	
	// removeNum
	public Integer removeNum (int num) {
		Integer aux;
		int pos = this.search(num);
		if (pos==-1) {
			return null;
		}
		aux = this.vetor[pos];
		for (int i = pos; i<quant-1; i++) {
			this.vetor[i] = this.vetor[i+1];
		}
		this.vetor[quant-1] = null;
		this.quant--;
		return aux;
	}
	// search
	public int search (int num) {
		for (int i = 0; i<quant; i++) {
			if (this.vetor[i] == num) {
				return i;
			}
		}
		return -1;
	}

	public String toString () {
		String aux = "| ";
		for (int i=0; i<quant; i++) {
			aux += this.vetor[i]+" | ";
		}
		return aux;
	}
	
	
}