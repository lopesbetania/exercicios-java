
import java.util.Scanner;

public class creditoBanco {
    public static void main(String[] args) {
        double saldo, credito;

        Scanner entrada= new Scanner(System.in);

        System.out.println("Digite o saldo médio do cliente no último ano: ");
        saldo=entrada.nextDouble();

    if (saldo<=200){
        credito=0;
    }
    else if (saldo>200 && saldo<=400){
        credito=saldo*0.1;
    }
    else {
        credito=saldo*0.2;
    }

    System.out.printf("O crédito disponível para o cliente é: R$ %.2f ", credito);

    }
}