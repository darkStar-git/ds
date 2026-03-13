import java.util.Scanner;

public class Aplicacao {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		Aluno[] a = new Aluno[4];
		
		for (int i = 0; i < 2; i++) {
			a[i] = new Aluno();
			a[i].nome = sc.nextLine();
			a[i].idade = sc.nextInt();
			a[i].cpf = sc.nextLine();
			a[i].email = sc.next();
		}
		
		for (int i = 0; i < 4; i++) {
			System.out.println("Aluno " + i + ": ");
			System.out.print();
		}
		
	}
}
