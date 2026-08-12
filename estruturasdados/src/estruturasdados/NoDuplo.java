package estruturasdados;

public class NoDuplo {
	private int valor;
	private NoDuplo ant, prox;
	
	public NoDuplo(int valor) {
		this.valor = valor;
		this.ant = null;
		this.prox = null;
	}

	public int getValor() {
		return valor;
	}

	public void setValor(int valor) {
		this.valor = valor;
	}

	public NoDuplo getAnt() {
		return ant;
	}

	public void setAnt(NoDuplo ant) {
		this.ant = ant;
	}

	public NoDuplo getProx() {
		return prox;
	}

	public void setProx(NoDuplo prox) {
		this.prox = prox;
	}
	
	@Override
	public String toString() {
		return "valor = " + valor ;
	}
	
}