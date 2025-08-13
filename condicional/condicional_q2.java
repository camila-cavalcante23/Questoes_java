package condicional;


import java.util.Scanner;

public class condicional_q2 {

	public static void main(String[] args) {
		
		Scanner  scan = new Scanner (System.in);
		
		
		int A = scan.nextInt();
		int B = scan.nextInt();
		
		if( A % B == 0 || B % A == 0) {
			System.out.println("são multiplos ");
		}else {
			System.out.println("não são ");
		}
		scan.close();
		
		}

}

