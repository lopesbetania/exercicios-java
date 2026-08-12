import java.util.Scanner;

public class ContaEnergia {
  public static void main(String args[]) {
     Scanner entrada= new Scanner(System.in);
     double consumo=0, total=0;
     System.out.println("Identifique o tipo de consumidor! ");
     System.out.println("I - Industrial  -   C - Comercial   -   R - Residencial");
     String tipo=entrada.nextLine();
     System.out.println("Informe seu consumo de energia em kW/h: ");
     consumo=entrada.nextDouble();
     
     if(tipo.equalsIgnoreCase("i")) {
         total=0.68*consumo+34;
     }
     else if(tipo.equalsIgnoreCase("c")) {
         total=0.37*consumo+45;
     }
     else if(tipo.equalsIgnoreCase("r")) {
         total=0.77*consumo-22;
     } else{
         System.out.println("Opção de consumidor inválida!");
     }
     
     System.out.printf("O total a ser pago de energia é de R$ %.2f ", total);
   
  }
}