package prova2Estrutuas;

public class FilaLSEInt {
	private NoInt head, tail;
	private int quant;
	
	public FilaLSEInt() {
		this.head = null;
		this.tail = null;
		this.quant = 0;
	}
	
	public int size () {
		return this.quant;
	}
	
	public boolean isEmpty () {
		if (this.quant==0) {
			return true;
		} 
		return false;
	}
	
	public NoInt peek () {
		return this.head;
	}
	
	// ENFILEIRAR
	public void enqueue (int num) {
		NoInt novo = new NoInt(num);
		
		if (this.isEmpty()) {
			this.head = novo;
		} else {
			this.tail.setProx(novo);
		}
		this.tail = novo;
		this.quant++;		
	}
	 
	// DESENFILEIRAR
	public NoInt dequeue () {
		NoInt aux = this.head;
		
		if (!isEmpty()) {
			if (this.quant==1) {
				this.tail = null;
			}
			this.head = this.head.getProx();
			this.quant--;
		}
		return aux;
	}

}