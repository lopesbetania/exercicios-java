package lista2;

public class FilaVetor {

    int[] vetor;
    int inicio;
    int fim;
    int quantidade;
    int capacidade;

    public FilaVetor(int capacidade) {
        this.capacidade = capacidade;
        vetor = new int[capacidade];
        inicio = 0;
        fim = -1;
        quantidade = 0;
    }

    public void enqueue(int valor) {
        if (quantidade == capacidade) {
            return;
        }

        fim = fim + 1;

        if (fim == capacidade) {
            fim = 0;
        }

        vetor[fim] = valor;
        quantidade = quantidade + 1;
    }

    public int dequeue() {
        if (quantidade == 0) {
            return -1;
        }

        int valor = vetor[inicio];

        inicio = inicio + 1;

        if (inicio == capacidade) {
            inicio = 0;
        }

        quantidade = quantidade - 1;

        return valor;
    }

    public int peek() {
        if (quantidade == 0) {
            return -1;
        }

        return vetor[inicio];
    }

    public boolean isEmpty() {
        if (quantidade == 0) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isFull() {
        if (quantidade == capacidade) {
            return true;
        } else {
            return false;
        }
    }
}