package matriz;

import java.util.Scanner;

public class Exercicio2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a[][] = new int[5][5];
		int soma = 0;
		
		for (int i = 0; i < 5; i++) {
			for(int j = 0; j < 5; j++) {
				System.out.print("Digite um número: ");
				a[i][j] = sc.nextInt();
				soma += a[i][j];
			}
			System.out.println();
		}
		System.out.println(soma);
	}
}
