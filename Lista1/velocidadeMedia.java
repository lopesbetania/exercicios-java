import java.util.Scanner;
/*Faça um programa que leia o nome de um piloto, uma distância percorrida em km e o tempo que o piloto 
levou para percorrê-la (em horas). O programa deve calcular a velocidade média em km/h, e exibir a 
seguinte frase: A velocidade média de XX foi YY km/h, onde XX é o nome do piloto, e YY é a velocidade média */
public class velocidadeMedia {  
    public static void main(String[] args) {
        float distancia, tempo, media = 0;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe o piloto da viagem: ");
        String nome=entrada.nextLine();

        System.out.print("Digite a distancia percorrida (em km): ");
        distancia = entrada.nextFloat();

        System.out.print("Digite o tempo gasto (em horas): ");
        tempo = entrada.nextFloat();

    if (tempo != 0) {
        media = distancia / tempo;
      } 
      else {
        System.out.println("Não houve distancia percorrida");
        
        }
    System.out.print("A velocidade media foi " + media + " km/h, onde o piloto foi o(a) Sr(a): "+ nome);
        
       
    }
}