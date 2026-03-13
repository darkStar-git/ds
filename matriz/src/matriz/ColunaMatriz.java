package matriz;

import java.util.Scanner;

public class ColunaMatriz {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int m[][] = new int[4][4];
		int b = 1;
		
		for(int i = 0; i < 4; i++) {
			for(int j = 0; j < 4; j++) {
				m[i][j] = b;
				b++;
			}
		}
		for(int i = 0; i < 4; i++) {
			System.out.print(m[i][0] + " ");
		}

	}

}
