package menu;

import java.util.Scanner;

public class MenuJogo {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		int option;

		do {

			System.out.println("Digite 1 para jogar Rocket league.");
			System.out.println("Digite 2 para jogar God of War.");
			System.out.println("Digite 3 para jogar Minecraft.");
			System.out.println("Digite 4 para jogar Subnautica.");
			System.out.println("Digite 5 para jogar Fortnite.");
			System.out.println("Digite 6 para fechar o jogo.");
			option = ler.nextInt();

			switch (option) {
			case 1:
				System.out.println("Jogando Rocket league...");
				break;
			case 2:
				System.out.println("Jogando God of War...");
				break;
			case 3:
				System.out.println("Jogando Minecraft...");
				break;
			case 4:
				System.out.println("Jogando Subnautica...");
				break;
			case 5:
				System.out.println("Jogando Fortnite...");
				break;
			case 6:
				System.out.println("Desligando...");
				break;
			default:
				System.out.println("Ocorreu um erro, tente novamente.");
			}

		} while (option != 6);

		System.out.println("Hora de ir dormir.");
		
		ler.close();
	}

}
