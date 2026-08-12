import java.util.Scanner;

public class Mdc {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("Digite o primeiro número inteiro: ");
        int num1 = ler.nextInt();
        System.out.println("Digite o segundo número inteiro: ");
        int num2 = ler.nextInt();

       int mdc=maximoDivisorComum(num1,num2);
       System.out.println("O Máximo Divisor Comum entre " + num1 + " e " + num2 + " é: " + mdc);
        ler.close();
    }

    public static int maximoDivisorComum(int num1, int num2) {
        int mdc=1;
        int div=Math.min(num1, num2);

        for(int i=div; i>=1; i--) {
            if(num1 % i == 0 && num2 % i == 0) {
                mdc = i;
                return mdc;
            }
        }
        return 1;

    }
}