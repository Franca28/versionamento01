package soma0;

import java.util.Scanner;

public class SomaAte0 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		int num;
		int soma = 0;
		
		System.out.println("Insira um número: ");
		num = ler.nextInt();
		soma += num;
		
		while (num != 0) {
			System.out.println("Insira um número: ");
			num = ler.nextInt();
			soma += num;
		}
		
		System.out.print("A soma dos números é: " + soma);
		
		
		ler.close();
	}

}
