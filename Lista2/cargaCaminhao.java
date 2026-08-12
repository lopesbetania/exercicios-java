import java.util.Scanner;
public class cargaCaminhao {
    public static void main(String[] args) {
        double codigo, peso, preco = 0, pesoConvertido;  

        Scanner entrada=new Scanner(System.in);

        System.out.println("Digite o código do caminhão: ");
        codigo=entrada.nextDouble();

        System.out.println("Digite o peso da carga: ");
        peso=entrada.nextDouble();
        pesoConvertido=peso*1000;

        if (codigo>=10 && codigo<=20){
            preco=peso*100;

        }
        else if (codigo>20 && codigo<=30){
            preco=peso*250;
            }
        else if (codigo>30 && codigo<=40){
            preco=peso*330;
        }
        else{
            System.out.println("Código inválido");
        }
    System.out.println("O peso da carga em quilos é: " + pesoConvertido + "kg.");
    System.out.println("O preço da carga em reais é R$ " + preco);
    }
}