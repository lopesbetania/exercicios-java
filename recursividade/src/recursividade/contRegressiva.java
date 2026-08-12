package recursividade;
import java.util.Scanner;

public class contRegressiva {
	public static void main(String[] args) {
		Scanner scan= new Scanner(System.in);
		int num;
		System.out.println("Informe um numero");
		num=scan.nextInt();
		
		contRegressiva(num);
	}
	
	public static void contRegressiva(int num) {
		if(num==0) {
			System.out.print(num+ " ");
			}
		else {
			System.out.print(num+" - ");
			contRegressiva(num-1);
		}
	}

}
