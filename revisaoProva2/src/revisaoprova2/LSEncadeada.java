package revisaoprova2;

public class LSEncadeada {
	
	private No primeiro, ultimo;
	private int tamanho;
		
	public void add(int valor) {
		No novo= new No(valor);
		this.primeiro=novo;
		this.tamanho++;
	}

	public int getTamanho() {
		return this.tamanho;
	}


	@Override
	public String toString() {
		return "LSEncadeada [primeiro " + primeiro + ", tamanho=" + tamanho + "]";
	}
	
}
