

import java.util.Scanner;

public class sequencial_q3 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner ( System.in);
		
		int A, B, C, D, diferen;
		
		A = scan.nextInt();
		B = scan.nextInt();
		C = scan.nextInt();
		D = scan.nextInt();
		
		diferen = A* B-C*D;
		System.out.println("Diferença =" + diferen);
		
		scan.close();
		
	}

}
