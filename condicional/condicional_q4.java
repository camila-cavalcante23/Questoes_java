package condicional;

import java.util.Scanner;

public class condicional_q4 {

	public static void main(String[] args) {
		
		Scanner scan = new  Scanner (System.in);
		
		int num = scan.nextInt();
		
		if( num < 0) {
			System.out.println("negativo");
		}else {
			System.out.println("positivo");
		}
		scan.close();
		
	}

}

