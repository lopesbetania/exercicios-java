package arvore;

public class NoArv {
	private NoArv esq, dir;
	private int valor;
	
	
	public NoArv(int valor) {
		this.valor= valor;
		this.esq = null;
		this.dir = null;
	}

	public int getValor() {
		return valor;
	}
	
	
	public void setValor(int valor) {
		this.valor = valor;
	}
	
	public NoArv getEsq() {
		return esq;
	}


	public void setEsq(NoArv esq) {
		this.esq = esq;
	}


	public NoArv getDir() {
		return dir;
	}


	public void setDir(NoArv dir) {
		this.dir = dir;
	}

	@Override
	public String toString() {
		return "Valor= " + valor;
	} 
	
	
	
	
}
