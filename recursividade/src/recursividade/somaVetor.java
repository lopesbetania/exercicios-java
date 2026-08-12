package recursividade;

public class somaVetor {

	public static void main(String[] args) {
		int[] vetor= {10, 20, 30, 40};
		int resultado, pos;
		resultado=somaVet(vetor, 0);
		System.out.print("Vetor: ");
		imprime(vetor,0);
		System.out.println( );
		System.out.println("Soma do vetor é: "+ resultado);
		

	}
	
	public static int somaVet(int[] vetor, int pos) {
		int soma=0;
		if(pos==vetor.length) {
			return 0;
		} else {
			return soma=vetor[pos]+somaVet(vetor, pos+1);
		}
	}
	
	public static void imprime(int[] vetor, int pos) {
		if(pos==vetor.length) {
			return;
		}
		else {
			System.out.print(vetor[pos]+"  ");
			imprime(vetor, pos+1);
		}
	}

}
