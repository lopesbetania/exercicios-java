import java.util.Scanner;

public class EhPar {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int numero = ler.nextInt();

        if (ehPar(numero)) {
            System.out.println(numero + " é um número par.");
        } else {
            System.out.println(numero + " é um número ímpar.");
        }

        ler.close();
    }

    public static boolean ehPar(int numero) {
        return numero % 2 == 0;
    }
}