package prova2Estrutuas;


public class LSEInt {
	/*
	 * prim, ult: objetos da classe NoInt
	 * quant: armazena a quantidade de Nós da Lista
	 */
	private NoInt prim, ult;
	private int quant;
	
	public LSEInt () {
		this.prim = null;
		this.ult = null;
		this.quant = 0;
	}
	
	// size() => retorna a quantidade de elementos da lista.
	public int size () {
		return this.quant;
	}
	
	// isEmpty() => retorna verdadeiro se a lista estiver vazia e falso caso contrário.
	public boolean isEmpty() {
		if (this.quant==0) { // if (this.prim == null)
			return true;
		} else {
			return false;
		}
	}
	
	// get (pos) => retorna o elemento que está na posição (parâmetro). 
	// Caso a posição não seja válida, retorna null.
	public NoInt get (int pos) {
		NoInt aux = this.prim;
		if (pos<0 || pos>=this.quant) {
			return null;
		} else if (pos == this.quant-1){
			return this.ult;
		} else {
			for (int i=0; i<pos; i++) {
				aux = aux.getProx(); // andar na lista, indo para o proximo
			}
			return aux;
		}
	}

	// search (numero) => procura o número na lista e retorna null se não achar
	// ou retorna o nó, se achar.
	public NoInt search (int numero) {
		NoInt aux = this.prim;
		
		while (aux != null) {
			if (aux.getValor()==numero) {
				return aux;
			} else {
				aux = aux.getProx();
			}
		}
		return null;
	}
	
	// add(num) -> adiciona num no final da lista
	public void addLast (int num) {
		NoInt no = new NoInt(num);
		if (isEmpty()) {
			this.prim = no;
		} else {
			this.ult.setProx(no);
		}
		this.ult = no;
		this.quant++;
	}
	

	// addFirst(num) -> adiciona num no inicio da lista
	public void addFirst (int num) {
		NoInt no = new NoInt(num);
		if (isEmpty()) {
			this.ult = no;
		} else {
			no.setProx(this.prim);
		}
		this.prim = no;
		this.quant++;
	}
	// add (num, pos) -> em uma posição qualquer
	public boolean add (int num, int pos) {
		if (pos<0 || pos>this.quant) {
			return false;
		} else if (pos == 0) {
			addFirst(num);
		} else if (pos == quant) {
			addLast(num);
		} else {
			NoInt novo = new NoInt(num);
			NoInt aux = this.get(pos-1);
			novo.setProx(aux.getProx());
			aux.setProx(novo);
			this.quant++;
		}
		
		
		return true;
	}
	// removeFirst
	public NoInt removeFirst () {
		NoInt noRemovido;
		
		if (this.isEmpty()) {
			return null;
		}
		noRemovido = this.prim;
		this.prim = this.prim.getProx();
		this.quant--;
		if (this.quant==0) {
			this.ult = null;
		}
		return noRemovido;
	}
	// removeLast
	public NoInt removeLast () {
		NoInt noRemovido, aux;
		
		if (this.isEmpty()) {
			return null;
		}
		noRemovido = this.ult;
		if (this.quant==1) {
			this.prim=null;
			this.ult = null;
		} else {
			aux = this.get(quant-2);
			aux.setProx(null);
			this.ult = aux;			
		}
		this.quant--;
		return noRemovido;
	}
	// remove (pos)
	public NoInt removePos (int pos) {
		NoInt noRemovido, anterior;
		
		if (pos<0 || pos>=this.quant) {
			return null;
		}
		if (pos==0) {
			return removeFirst();
		}
		if (pos==this.quant-1) {
			return removeLast();
		}
		anterior = get(pos-1);
		noRemovido = anterior.getProx(); //noRemovido = get(pos);
		anterior.setProx(noRemovido.getProx());
		this.quant--;
		return noRemovido;
		
	}
	// remove (elemento)
	public NoInt remove (int valor) {
		NoInt atual, ant;
		
		if (isEmpty()) {
			return null;
		}
		if (this.prim.getValor()==valor) {
			return this.removeFirst();
		}
		if (this.ult.getValor()==valor) {
			return this.removeLast();
		}
		atual = this.prim.getProx();
		ant = this.prim;
		while (atual!= this.ult) {
			if (atual.getValor()==valor) {
				ant.setProx(atual.getProx());
				this.quant--;
				return atual;
			}
			ant = atual;
			atual = atual.getProx();
		}
		return null;
	}
	
	public String toString() {
		String temp="";
		NoInt aux = this.prim;
		
		while (aux != null) {
			temp += aux.getValor()+"  ";
			aux = aux.getProx();
		}
		return temp;
	}
	
}