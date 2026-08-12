import java.util.Scanner;
public class ContaNome {
    public static void main(String[] args) {
        Scanner ler= new Scanner(System.in);
        String nome;

        System.out.println("Digite seu nome completo: ");
        nome= ler.nextLine();
        int resultado=contarNomes(nome);
        System.out.println("Seu nome completo possui " + (resultado + 1) + " nomes.");
        
        String palavra;
        System.out.println("Digite uma palavra: ");
        palavra= ler.nextLine();
       
        String invertida=inverterPalavra(palavra);
        System.out.println("A palavra invertida é: " + invertida);

        ler.close();
        
     } 
    public static int contarNomes(String nome) {
        int cont=0;
        for(int i=0; i<nome.length(); i++) {
            if(nome.charAt(i) == ' ') {
                cont++;
            }
        }   
     return cont;   
    }

    public static String inverterPalavra(String palavra) {
        String palavraInvertida = "";
        for(int i= palavra.length()-1; i>=0; i--) {
            palavraInvertida += palavra.charAt(i);
        }
        return palavraInvertida;
    }
}