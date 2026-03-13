package matriz;

import java.util.Scanner;

public class DiagonalMatriz {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int m[][] = new int[4][4];
		int d [] = new int[4];
		int numero = 1;
		
		for(int i = 0; i < 4; i++) {
			for(int j = 0; j < 4 ; j++) {   
				m[i][j] = numero;
				numero++;
				if(i == j) {
					d[i] = m[i][j];
				}
				
			}
		}
		for(int i = 0; i < 4; i++) {
			System.out.print(d[i] + " ");
		}
	}
}
