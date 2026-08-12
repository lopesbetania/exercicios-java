import java.util.Scanner;
public class PrimeiroNome {
    public static void main(String[] args) {
     Scanner ler =new Scanner(System.in);
     String nomeCompleto = "";

     System.out.println("Digite seu nome e sobrenome: ");
     nomeCompleto= ler.nextLine();

     String primeiroNome=obterNome(nomeCompleto);
     System.out.println("Seu primeiro nome é: " + primeiroNome);
        ler.close();
    } 

    public static String obterNome(String nomeCompleto) {
        String primeiroNome = "";
        for(int i=0; i<nomeCompleto.length(); i++) {
            if(nomeCompleto.charAt(i) == ' ') {
                break;
            } else {
                primeiroNome += nomeCompleto.charAt(i);
            }
        } 
        return primeiroNome;
    }

}