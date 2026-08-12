/* Construa um algoritmo que, tendo como dados de entrada dois pontos quaisquer no plano, P(x1,y1) e  
P(x2,y2), escreva a distância entre eles. A fórmula que efetua tal cálculo é:  */

import java.util.Scanner;

public class distanciaPontos {
    public static void main(String[] args) {

        Scanner entrada= new Scanner(System.in);
        double xA,xB, yA,yB;
        double diferencaX, diferencaY;

        System.out.println("Coordenadas do ponto A");
        System.out.println("Digite a coordenada x, depois coordenada ydo ponto A: ");
        xA=entrada.nextDouble();
        yA=entrada.nextDouble();

        System.out.println("Coordenadas do ponto B");
        System.out.println("Digite a coordenada x, depois coordenada y do ponto B: ");
        xB=entrada.nextDouble();
        yB=entrada.nextDouble();

        diferencaX = xB-xA;
        diferencaY = yB-yA;

        double distancia = Math.sqrt((Math.pow(diferencaX, 2)) + (Math.pow(diferencaY, 2)));
        System.out.print("A distancia entre os pontos A e B é: " + distancia);

        
    }
}