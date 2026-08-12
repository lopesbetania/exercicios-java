import java.util.Scanner;

public class  EstudoConceito {
  public static void main(String args[]) {
     Scanner entrada= new Scanner(System.in);
     double nota;
     String aluno;
     
     System.out.println("Informe seu nome: ");
     aluno=entrada.nextLine();
     System.out.println("Informe a nota final de "+aluno);
     nota=entrada.nextDouble();
     if (nota>=0) {
        if(nota<40){
            System.out.println("O aluno "+aluno+" foi - Reprovado - ");
         } else if(nota<=59){
            System.out.println("O aluno "+aluno+" está de Recuperação ");
         } else if(nota<=79){
            System.out.println("O aluno "+aluno+" foi Aprovado! :D ");
         } else {
            System.out.println("O aluno "+aluno+" foi Aprovado com Honra! ");
         }
    } else {
        System.out.println("Algum dado foi inserido errado. Verifique e tente novamente!");
    }
        entrada.close();
  }
}
