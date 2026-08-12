import java.util.Scanner;

public class lojaConstroi {
    public static void main (String[] args) {

    Scanner entrada = new Scanner(System.in);

    int qtdeCobre, qtdeAluminio;
    double total, desconto=0;

    System.out.println("Haste de cobre: R$ 2,00");
    System.out.println("Haste de alumínio: R$ 4,00");

    System.out.println("Digite a quantidade de hastes de cobre: ");
    qtdeCobre=entrada.nextInt();

    System.out.println("Digite a quantidade de hastes de aluminio: ");
    qtdeAluminio = entrada.nextInt();

    total = qtdeCobre*2+qtdeAluminio*4;

    if (qtdeCobre+qtdeAluminio < 5) {
    desconto=0;
    }     else if (qtdeCobre+qtdeAluminio <15) {
    desconto= (total)*0.1;
    }    else if(qtdeCobre+qtdeAluminio < 20) {
    desconto= (total)*0.15;
    }     else {
    desconto = (total)*0.2;
     }
    System.out.printf("O total a ser pago é de R$ %.2f", total-desconto);
    entrada.close();
  }
}