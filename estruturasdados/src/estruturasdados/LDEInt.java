package estruturasdados;

public class LDEInt {
	
		private NoDuplo prim;
		private NoDuplo ult; 
		private int tamanho;
	

		public LDEInt() {
		this.prim=null;
		this.ult=null;
		this.tamanho=0;
		}
	
	public int getTamanho() {
		return tamanho;
	}
	
	public boolean isEmpty() {
		if(this.tamanho==0) {
			return true;
		} else {
			return false;
		}
	}
	
	public Integer getPos(int posicao) {
		if(posicao>=0 && posicao<tamanho) {
			NoDuplo atual = this.prim;
			for(int i=0; i<posicao; i++) {
				atual=atual.getProx();
		}
			return atual.getValor();		}
		else {
			return null;
		}
	}
	
	public void addFrist(int valor) {
		NoDuplo novo= new NoDuplo(valor);
		if(isEmpty()) {
			this.prim=novo;
			this.ult=novo;
		} else {
			novo.setProx(this.prim);
			this.prim.setAnt(novo);
			this.prim=novo;
		}
			this.tamanho++;	
	}
	public void addLast(int valor) {
		NoDuplo novo = new NoDuplo(valor);
		if(isEmpty()) {
			this.prim=novo;
			this.ult=novo;
		} else {
			novo.setAnt(this.ult);
			this.ult.setProx(novo);
			this.ult=novo;
		}
		this.tamanho++;
		}
	
	public void add(int posicao, int valor) {
		if (posicao < 0 || posicao > tamanho) {
			return;
		}
		if(posicao==0) {
			  addFrist(valor);
			} 
		if (posicao == tamanho) {
			    addLast(valor); 
			    }
		else {
			NoDuplo atual = this.prim;
			for(int i=0; i<posicao; i++) {
				atual=atual.getProx();
			}
			NoDuplo novo= new NoDuplo(valor);
			NoDuplo anterior = atual.getAnt(); //criar referencia para anterior do atual;
			novo.setProx(atual);
			novo.setAnt(anterior);
			anterior.setProx(novo);
			atual.setAnt(novo);
			this.tamanho++;
		}
	}
	
	public NoDuplo removeFirst() {
		if(isEmpty()) {
			return null;
		}
		NoDuplo noRemovido= this.prim;
		if(this.tamanho==1) {
			this.prim=null;
			this.ult=null;
		}
		else {
			this.prim=this.prim.getProx();
			this.prim.setAnt(null);
		}
		this.tamanho--;
		return noRemovido;
	}
	
	public NoDuplo removeLast() {
		if(isEmpty()) {
			return null;
		}
		NoDuplo noRemovido=this.ult;
		if(this.tamanho==1) {
			this.prim=null;
			this.ult=null;
		}
		else {
			this.ult=this.ult.getAnt();
			this.ult.setProx(null);
		}
		this.tamanho--;
		return noRemovido;
	}
	
	public NoDuplo remove(int posicao) {
		if (posicao < 0 || posicao >= tamanho || isEmpty()) {
	        return null; 
	    }
		else if (posicao == 0) {
	       return removeFirst(); 
	    }
		else if (posicao == tamanho - 1) {
	        return removeLast();
	    }
		else {
			NoDuplo atual = this.prim;
			for(int i=0; i<posicao; i++){
			atual=atual.getProx(); }
			NoDuplo ant= atual.getAnt();
			NoDuplo prox=atual.getProx();
			
			ant.setProx(prox);
			prox.setAnt(ant);			
			this.tamanho--;
			return atual;
		}
	}
	
	public void listar() {
		if(isEmpty()) {
			System.out.println("Lista vazia");
			return;
		}
		NoDuplo atual = this.prim;
		while(atual!=null) {
			System.out.println(atual.getValor() + " - ");
			atual=atual.getProx();
		}
		System.out.println("null");
	}
	
	public int pesquisar(int valor) {
		NoDuplo aux=this.prim;
		int contador=0;
		while(aux!=null) {
			if(aux.getValor()==valor) {
				return contador;
			}
			aux=aux.getProx();
			contador++;
		}
		return -1; //em dúvida do que retornar, do que colocar aqui
	}
		
}