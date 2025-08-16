package calc10;

import java.util.Scanner;

public class Calc10num {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		int n = 1;
		int num;
		int soma = 0;
		int par = 0;
		double mediapar = 0;
		double media = 0;

		while (n <= 10) {
			System.out.println("Insira um número: ");
			num = ler.nextInt();
			if (num % 2 == 0) {
				par++;
				mediapar += num;
			}
			soma += num;
			media += num;
			n++;
		}
		
		mediapar = mediapar / par;
		media = media / 10;
		
		System.out.println("A soma dos números é: " + soma);
		System.out.println("A média dos números pares é: " + mediapar);
		System.out.println("A média de todos os números é: " + media);
		
		ler.close();

	}

}
