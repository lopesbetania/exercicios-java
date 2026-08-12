import java.util.Scanner;
/*Realizarei uma viagem de vários dias em meu automóvel, e gostaria de saber a quilometragem média por 
litro de gasolina. Para isto, anotarei a quilometragem no velocímetro ao sair de viagem, e depois ao chegar. 
Também vou somar toda a gasolina que comprar para o carro. Você poderia fazer um programa que me 
desse, com estes dados, quantos km fiz, em média, por litro de gasolina? */
public class consumoEx2 {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);

        double kmInicial, kmFinal, litrosConsumidos, consumoMedio;

        System.out.print("Digite a quantidade de km ao sair de viagem: \n");
        kmInicial = entrada.nextDouble();

        System.out.print("Digite a quantidade de km ao chegar de viagem: \n");
        kmFinal = entrada.nextDouble();

        System.out.print("Digite a quantidade de litros consumidos: ");
        litrosConsumidos = entrada.nextDouble();

        consumoMedio = (kmFinal - kmInicial) / litrosConsumidos;

        System.out.printf("O consumo de gasolina medio é: %.2f km/l\n", consumoMedio);

        entrada.close();
    }
}