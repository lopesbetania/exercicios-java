import java.util.Scanner;

public class exercicio1 {
    public static void main(String[] args) {
        System.out.println("Media ponderada de tres valores");
        Scanner entrada=new Scanner(System.in);

        int num1, num2, num3;
        double mediaPonderada;

        System.out.print("Digite o primeiro numero: ");
        num1 = entrada.nextInt();

        System.out.print("Digite o segundo numero: ");
        num2 = entrada.nextInt();

        System.out.print("Digite o terceiro numero: ");
        num3 = entrada.nextInt();

        mediaPonderada = (num1 * 2 + num2 * 3 + num3 * 5) / 10.0;

        System.out.println("A media ponderada e: " + mediaPonderada);
    }
}
