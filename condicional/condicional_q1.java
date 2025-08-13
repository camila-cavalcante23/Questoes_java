package condicional;

import java.util.Scanner;

public class condicional_q1 {
	/*
	 * Leia a hora inicial e a hora final de um jogo. 
	 * A seguir calcule a duração do jogo, sabendo que o mesmo 
	 * pode começar em um dia e terminar em outro, tendo uma duração 
	 * mínima de 1 hora e máxima de 24 horas.

     Entrada:   16 2  Saída: O JOGO DUROU 10 HORA(S)

	 */
	
	public static void main(String[] args) {
		
		Scanner  scan = new Scanner (System.in);
		
		int horaInicial = scan.nextInt();
		int horaFinal = scan.nextInt();
		
		int duracao; 
		
		if (horaInicial< horaFinal) {
			
			duracao = horaFinal - horaInicial;
			
		}
		
		else {
			duracao = 24 - horaInicial + horaFinal;
		}
		
		System.out.println("O jogo durou" + duracao + "horas(s)");
			
		scan.close();
		
		
	}

}
