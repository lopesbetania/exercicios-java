
import java.util.Scanner;

/*Escrever um algoritmo que lê: 
a) a porcentagem do IPI a ser acrescido no valor das peças  
b) o código da peça 1, valor unitário da peça 1, quantidade de peças 1  
c) o código da peça 2, valor unitário da peça 2, quantidade de peças 2  
O algoritmo deve calcular o valor total a ser pago e apresentar o resultado.  
Fórmula: (valor1*quant1 + valor2*quant2)*(IPI/100 + 1) */

public class exercicio9 {
    public static void main(String[] args) {
        Scanner enter = new Scanner(System.in);
        double ipi, valor1, valor2, total;
        int codigo1, codigo2, quant1, quant2;

        System.out.println("Digite a porcentagem do IPI a ser acrescido no valor das peças: ");
        ipi=enter.nextDouble();

        //Leitura peça 1
        System.out.println("Digite o código da peça 1: ");
        codigo1=enter.nextInt();

        System.out.println("Digite o valor unitário da peça 1: ");
        valor1=enter.nextDouble();

        System.out.println("Quantidade de peças 1: ");
        quant1=enter.nextInt();

        //Leitura peça 2
        System.out.println("Digite o código da peça 2: ");
        codigo2= enter.nextInt();

        System.out.println("Digite o valor unitário da peça 2: ");
        valor2=enter.nextDouble();

        System.out.println("Quantidade de peças 2: ");
        quant2=enter.nextInt();

        total = (valor1 * quant1 + valor2 * quant2) * (ipi / 100 + 1);
        System.out.printf("O valor total a ser pago é: %.2f \n", total);

        System.out.println("Peça 1 tem código: "+ codigo1 +  " e foram compradas " + quant1 + " unidades.");
        System.out.println("Peça 2 tem código: "+ codigo2 +   " e foram compradas " + quant2 + " unidades.");
        enter.close();

    }
}