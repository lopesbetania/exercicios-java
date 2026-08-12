import java.util.Scanner;

    public class PrimoComposto {
        public static void main(String[] args) {
            Scanner ler = new Scanner(System.in);
            System.out.println("Digite um número inteiro: ");
            int numero = ler.nextInt();

            boolean resultado=ehPrimo(numero);
            if(resultado) {
                System.out.println(numero + " é um número primo.");
            } else {
                System.out.println(numero + " é um número composto.");
            }
            ler.close();
        }

        public static boolean ehPrimo(int num) {
           int cont=2;
              for(int i=2; i<num; i++) {
                if(num % i == 0) {
                     cont++;
                }
             }

             if(cont>2) {
                return false;
             } else
                return true;
             }
        } 
          