

import java.util.Locale;
import java.util.Scanner;

public class sequenciaç_q4 {

	public static void main(String[] args) {
		
		
		Locale.setDefault(Locale.US);
		Scanner scan = new Scanner( System.in);
		
		System.out.println(" digite o que foi pedido");
		
		
		int numero, horas;
		double valorHora, salario;
		
		numero=scan.nextInt();
		horas = scan.nextInt();
		valorHora= scan.nextDouble();
		
		salario = valorHora * horas;
		
		System.out.println("numero" + numero);
		System.out.printf("Salario = U$  %.2f%n", salario);

		scan.close();
		
		}

}
