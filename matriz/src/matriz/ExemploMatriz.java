package matriz;

import java.util.Scanner;

public class ExemploMatriz {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int m[][] = new int[4][4];
		int num = 1;
		
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				System.out.print("Coluna " + i + ", linha " + j + ": ");
				m[i][j] = num;
				num++;
			}
		}
		
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				System.out.print(m[i][j] + " ");
				if(m[i][j] < 10) {
					System.out.println("0" + m[i][j]);
				}
			}
			System.out.println();
		}
		
	}
}
