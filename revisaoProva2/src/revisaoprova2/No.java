package revisaoprova2;

public class No {
	private No proximo;
	private int valor;
	//private int quant;

	public No(Integer valor) {
		this.valor = valor;
		this.proximo = null;
		
		//this.quant=0;
	}

	public No getProx() {
		return proximo;
	}

	public void setProx(No proximo) {
		this.proximo = proximo;
	}

	public Integer getValor() {
		return valor;
	}

	public void setValor(int valor) {
		this.valor = valor;
	}
	
		
	//public int tamanho() {
		//return quant;
	//}

	

	@Override
	public String toString() {
		return "No = " +valor+ " proximo= "+proximo+"]";
	}



}
