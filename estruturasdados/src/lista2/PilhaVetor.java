package lista2;

public class PilhaVetor {

    int[] vetor;
    int topo;
    int quantidade;
    int capacidade;

    public PilhaVetor(int capacidade) {
        this.capacidade = capacidade;
        vetor = new int[capacidade];
        topo = -1;
        quantidade = 0;
    }

    public void push(int valor) {
        if (quantidade == capacidade) {
            return;
        }

        topo = topo + 1;
        vetor[topo] = valor;
        quantidade = quantidade + 1;
    }

    public int pop() {
        if (quantidade == 0) {
            return -1;
        }

        int valor = vetor[topo];
        topo = topo - 1;
        quantidade = quantidade - 1;

        return valor;
    }

    public int top() {
        if (quantidade == 0) {
            return -1;
        }

        return vetor[topo];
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