package cassinoFrança;

import java.util.Random;
import java.util.Scanner;

public class CassinoF {

	public static void main(String[] args) throws InterruptedException {
		Random gerar = new Random();
		Scanner ler = new Scanner(System.in);

		int aposta;
		int a = gerar.nextInt(1, 3);
		double apostar;
		double carteira = 100;

		System.out.println("Bem-vindo as apostas.");
		Thread.sleep(3000);
		System.out.printf("Você tem atualmente R$%.2f%n", carteira);
		do {

			System.out.println("Quanto você quer apostar?");
			apostar = ler.nextDouble();
			System.out.println("Em qual número deseja apostar, 1 ou 2?");
			aposta = ler.nextInt();
			Thread.sleep(2000);
			System.out.println(a);

			if (apostar <= carteira && aposta <= 2 && aposta > 0) {

				if (aposta == a) {
					Thread.sleep(1000);
					System.out.println("Que sorte, você ganhou!");
					apostar *= 2;
					carteira += apostar;
					System.out.printf("Seu dinheiro agora é R$%.2f%n", carteira);
				} else if (a != aposta) {
					Thread.sleep(1000);
					System.out.println("Que pena, você perdeu!");
					carteira -= apostar;
					System.out.printf("Seu dinheiro agora é R$%.2f%n", carteira);
				}
			} else {
				System.out.println("Ocorreu um erro, tente novamente");
			}

		} while (carteira >= 10);

		System.out.println("Seu dinheiro para apostar acabou, que azar.");

		ler.close();
	}
}