
import java.util.Scanner;

/* Construa um algoritmo que leia dois números inteiros e verifique se a divisão seja indeterminada 
(denominador igual a zero). Em caso afirmativo imprima a seguinte mensagem: "Divisão Indeterminada", do contrário
imprima o resultado da divisão. Considere a divisão do primeiro pelo segundo. */

public class divisao {
    public static void main(String[] args) {
        int num1, num2;

        Scanner entrada=new Scanner(System.in);
        System.out.println("Digite o primeiro número: ");
        num1=entrada.nextInt();
        System.out.println("Digite o segundo número: ");
        num2=entrada.nextInt();

        if(num2==0){
            System.out.println("Divisão Indeterminada");
        }else{
            System.out.println("Resultado da divisão: " + (num1/num2));
        }
        entrada.close();
    }
}