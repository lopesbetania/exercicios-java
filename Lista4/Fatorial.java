import java.util.Scanner;

    public class Fatorial {
    public static void main (String[] args) {

      Scanner ler=new Scanner(System.in);
        System.out.println("Digite um número inteiro");
        int numero=ler.nextInt();

        long resultado=Fatorial(numero);
        System.out.println("O fatorial de "+numero+" é: "+resultado);

        ler.close();
    }
    
    public static long Fatorial (int numero){
         long fatorial=1;
        if(numero==0) {
            return 1; 
        }
        else {
            for(int x=1; x<=numero; x++){
                fatorial = fatorial * x;
            }
      }
    return fatorial;
    }
}