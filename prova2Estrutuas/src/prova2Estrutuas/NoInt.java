package prova2Estrutuas;

public class NoInt {
	private int valor;
	private NoInt prox;
	
	public NoInt(int valor) {
		this.valor = valor;
		this.prox = null;
	}

	public int getValor() {
		return valor;
	}

	public void setValor(int valor) {
		this.valor = valor;
	}

	public NoInt getProx() {
		return prox;
	}

	public void setProx(NoInt prox) {
		this.prox = prox;
	}

	@Override
	public String toString() {
		return "valor = " + valor ;
	}
	

}

