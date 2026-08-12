import java.util.Scanner;

public class  TempoJogo {
  public static void main(String args[]) {
     Scanner entrada= new Scanner(System.in);
     int horaInicial, minInicial, horaFinal, minFinal;
     
     System.out.println("Informe a hora que o jogo começou (00h - 23h): ");
     horaInicial=entrada.nextInt();
     System.out.println("Informe os minutos que o jogo começou (0min - 59min): ");
     minInicial=entrada.nextInt();
     
     System.out.println("Informe a hora que o jogo terminou (00h - 23h): ");
     horaFinal=entrada.nextInt();
     System.out.println("Informe os minutos que o jogo terminou (0min - 59min): ");
     minFinal=entrada.nextInt();
     
     int tempoInicial = horaInicial*60 + minInicial;
     int tempoFinal= horaFinal*60 + minFinal;
     int tempo;
     if(tempoFinal>=tempoInicial){
         tempo=tempoFinal-tempoInicial;
     }
     else{
         tempo=((24*60 - tempoInicial) + tempoFinal);
     }

     int duracaoHora;
     duracaoHora= tempo/60;
     int duracaoMin;
      duracaoMin = tempo%60;
     
     System.out.println("O tempo de jogo é de "+duracaoHora+" horas e "+duracaoMin);
        entrada.close();
  }
}