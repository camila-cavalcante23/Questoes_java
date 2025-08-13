import java.util.Scanner;

public class sequencial_q1 {
	
	/*Faça um programa para ler dois valores inteiros, 
	e depois mostrar na tela a soma desses números 
	com uma mensagem explicativa, conforme exemplos.
    Exemplos: Entrada:10 30  Saída:  SOMA = 40 */

	public static void main(String[] args) {
		
		Scanner scan = new Scanner ( System.in);
		
		int A, B, soma;
		
		A = scan.nextInt();
		B = scan.nextInt();
		
		soma = A + B;
		
		System.out.println("Soma = " + soma);
		
		scan.close();
		
		
		
		
		
	}

}
