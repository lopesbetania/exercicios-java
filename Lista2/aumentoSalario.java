
import java.util.Scanner;

/* Faça um algoritmo que leia o salário e o código do cargo de um funcionário e calcule o 
novo salário. Se o cargo do funcionário não estiver na tabela, ele deverá receber 5% de aumento. Imprima o 
salário antigo, o novo salário e a diferença. (utilize a estrutura ESCOLHA) 
Código do Cargo Percentual 
101 (Gerente) 10% 
102 (Engenheiro) 20% 
103 (Técnico) 30% */

public class aumentoSalario {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        double salario, salarioNovo, diferenca;

        System.out.print("Digite o salário do funcionário: ");
        salario=entrada.nextDouble();
        System.out.print("Digite o código do cargo do funcionário: ");
        int codigo=entrada.nextInt();

        switch(codigo){
            case 101:
                salarioNovo=salario*1.1;
                break;
            case 102:
                salarioNovo=salario*1.2;
                break;
            case 103:
                salarioNovo=salario*1.3;
                break;
            default:
                salarioNovo=salario*1.05;
        }
        diferenca=salarioNovo-salario;
        System.out.printf("Salário antigo: R$ %.2f\n", salario);
        System.out.printf("Novo salário: R$ %.2f\n", salarioNovo);
        System.out.printf("Diferença: R$ %.2f\n", diferenca);
        entrada.close();
    }
}