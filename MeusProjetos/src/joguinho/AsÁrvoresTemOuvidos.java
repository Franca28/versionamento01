package joguinho;

import java.util.Random;
import java.util.Scanner;

public class AsÁrvoresTemOuvidos {

	public static void main(String[] args) throws InterruptedException {
		Scanner ler = new Scanner(System.in);
		Random gerar = new Random();

		// INTRODUÇÃO
		System.out.println("Bem-vindos(as)!");
		Thread.sleep(2000);
		System.out.println("Este é um jogo em duplas, certifique-se que ambos olhem a tela.");
		Thread.sleep(2000);
		System.out.println("Digite o seu nome e da sua dupla para começar:");
		String P1 = ler.next();
		P1 = P1.substring(0, 1).toUpperCase().concat(P1.substring(1));
		String P2 = ler.next();
		P2 = P2.substring(0, 1).toUpperCase().concat(P2.substring(1));
		System.out.println("Jogadores: " + P1 + " e " + P2);
		Thread.sleep(1000);
		System.err.println("LEIAM COM ATEÇÃO OS TEXTOS EM VERMELHO!");
		Thread.sleep(2000);
		System.out.println("Aperte enter para começar.");
		ler.nextLine();
		ler.nextLine();

		// COMEÇO
		System.out.println("Pular diálogo? (Y👍/N👎)");
		String op = ler.next();
		if (op.equalsIgnoreCase("n") == true) {
			System.out.println(P1 + " e " + P2 + " estão andando pela rua quando percebem um cartaz em um poste: ");
			Thread.sleep(4000);
			System.out.println("---R$100.000,00 PARA QUEM ENTRAR NA FLORESTA ASSOMBRADA---");
			Thread.sleep(2000);
			System.out.println(P1 + " - Olha! Cem mil reais!!, vamos participar!\n( $ _ $ )");
			Thread.sleep(3500);
			System.out.println(P2 + " - Não sei não... Isso tá com cara de golpe.");
			Thread.sleep(3500);
			System.out.println(P1 + " - Para de graça, nem deve ser assombrada, vamos lá para ver.");
			Thread.sleep(3500);
			System.out.println(P2 + " - Tá bom, o máximo que pode acontecer é se perdermos na floresta.");
			Thread.sleep(3500);
			System.out.println(P1 + " - Seja mais otimista " + P2 + ", nós vamos conseguir esse dinheiro.");
			Thread.sleep(3500);
			System.out.println(
					"Após isso, foram até o local indicado, porém, como qualquer pessoa, não leram as letras miúdas.");
			Thread.sleep(3500);
			System.err.println("NÚMERO RECOMENDADO DE PESSOAS: 10\nRISCO DE VIDA!☠️☠️☠️☠️");
			Thread.sleep(5000);
			System.out.println("Chegando na floresta, encontram uma placa escrita:");
			Thread.sleep(2500);
			System.err.println("SEM VOLTA APÓS ENTRAR!!!!");
			Thread.sleep(2000);
			System.out.println(P1 + " - Ai que medo, estou me borrando aqui.");
			Thread.sleep(3500);
			System.out.println(P2 + " - Se eu fosse você, levaria a sério, quem sabe o que pode ter lá dentro?");
			Thread.sleep(3500);
			System.out.println(P1 + " - Besteira, já fui em várias casas assombradas e nunca gritei.\nᕦ(ò_óˇ)ᕤ");
			Thread.sleep(3500);
			System.out.println(P2 + " - Bom, boa sorte então " + P1 + " Sem Medo.\n￣へ￣");
			Thread.sleep(3500);
			System.out.println(P1 + " e " + P2 + " - Vamos!");
			Thread.sleep(1000);

		}

		for (int limp = 0; limp < 20; limp++) {
			System.out.println();
		}

		// MAPA
		String nomeP = "J";
		int posicaoX = 0, posicaoY = 0;
		char evento = 'n';
		int contEvento = 0;
		char nome = 'n';

		String[][] mapa = { 
				{ nomeP, "■", "■", "■", "P" }, 
				{ " ", "■", "■", "■", " " }, 
				{ " ", " ", " ", " ", " " },
				{ "C", " ", " ", "■", "■" }, 
				{ "■", "M", " ", "■", "I" }, 
				};

		System.out.println("         ----Mapa----");

		for (int l = 0; l < 5; l++) {
			for (int c = 0; c < 5; c++) {
				System.out.print(mapa[l][c] + " ");
			}
			System.out.println();
		}
		System.out.println("LEGENDA:");
		System.out.println("J = Jogadores, C = Casa dos Portais, M = Montanhas Escuras, "
				+ "P = Portão das Almas Perdidas, " + "I = Ilha dos Extintos, ■ = Floresta.");

		int dir;
		do {
			System.out.println();
			System.out.println("Para qual lado deseja se mover?");
			System.out.println("1 - Direita");
			System.out.println("2 - Esquerda");
			System.out.println("3 - Cima");
			System.out.println("4 - Baixo");
			dir = ler.nextInt();
			switch (dir) {
			case 1:
				if (posicaoX < 4 && mapa[posicaoY][posicaoX + 1] != "■") {

					for (int limp = 0; limp < 100; limp++) {
						System.out.println();
					}

					mapa[posicaoY][posicaoX] = " ";
					mapa[posicaoY][posicaoX += 1] = nomeP;
				} else {
					for (int limp = 0; limp < 100; limp++) {
						System.out.println();
					}

					System.out.println("A densa floreta não deixa você passar.");
				}
				break;
			case 2:
				if (posicaoX > 0 && mapa[posicaoY][posicaoX - 1] != "■") {

					for (int limp = 0; limp < 100; limp++) {
						System.out.println();
					}

					mapa[posicaoY][posicaoX] = " ";
					mapa[posicaoY][posicaoX -= 1] = nomeP;
				} else {

					for (int limp = 0; limp < 100; limp++) {
						System.out.println();
					}

					System.out.println("A densa floreta não deixa você passar.");
				}
				break;
			case 3:
				if (posicaoY > 0 && mapa[posicaoY - 1][posicaoX] != "■") {

					for (int limp = 0; limp < 100; limp++) {
						System.out.println();
					}

					mapa[posicaoY][posicaoX] = " ";
					mapa[posicaoY -= 1][posicaoX] = nomeP;
				} else {

					for (int limp = 0; limp < 100; limp++) {
						System.out.println();
					}

					System.out.println("A densa floreta não deixa você passar.");
				}
				break;
			case 4:
				if (posicaoY < 4 && mapa[posicaoY + 1][posicaoX] != "■") {

					for (int limp = 0; limp < 100; limp++) {
						System.out.println();
					}

					mapa[posicaoY][posicaoX] = " ";
					mapa[posicaoY += 1][posicaoX] = nomeP;
				} else {

					for (int limp = 0; limp < 100; limp++) {
						System.out.println();
					}

					System.out.println("A densa floreta não deixa você passar.");
				}
				break;
			default:

				for (int limp = 0; limp < 100; limp++) {
					System.out.println();
				}

				System.out.println("Opção inválida, tente de novo.");
				break;
			}

			// CASA ASSOMBRADA
			if (mapa[posicaoY][posicaoX] == mapa[3][0] && contEvento == 0) {
				evento = 's';
				System.out.println(P1 + " e " + P2 + " caminham pela trilha da floresta, pisando em folhas,"
						+ "\ngalhos secos e grama, até chegarem em uma casa, "
						+ "\neles entram e acabam se deparando com uma porta " + "estranha, nela escrito:");
				Thread.sleep(3000);
				System.err.println("Batam à porta 0101 + 0F vezes, vocês têm 5 chances...");
				Thread.sleep(2000);
				int resp, att = 5;
				do {
					System.out.println("Quantas vezes eles precisam bater à porta?");
					resp = ler.nextInt();
					att--;
					System.out.println("Toc, toc, toc...");
					Thread.sleep(3000);
					if (resp == 20) {
						if (att == 1) {
							System.out.println("O rosto desaparece, junto com a porta, revelando um portal de gelo.");
							evento = 'n';
							contEvento = 1;
						} else {
							System.out.println("A porta se abre devagar, revelando um portal, dele sai uma aura fria.");
							evento = 'n';
							contEvento = 1;
						}
					} else if (att == 0) {
						System.out.println("A porta se enfurece e mata os dois.");
						System.err.println("💀FIM DE JOGO💀");
						System.out.println("Aperte enter para recomeçar.");
						ler.nextLine();
						ler.nextLine();
						mapa[posicaoY][posicaoX] = "C";
						mapa[posicaoY -= 3][posicaoX] = nomeP;
						break;
					} else if (att == 1) {
						System.out.println(
								"Um rosto aparece na porta, mostrando os dentes afiados, é a sua última chance.\n(►WVWVW◄)");
						Thread.sleep(1000);
						System.out.println("Tentativas restantes: " + att);
					} else if (att <= 3) {
						System.out.println("A porta se estreceme e range mais alto, tente de novo.\n(´。＿。｀)");
						Thread.sleep(1000);
						System.out.println("Tentativas restantes: " + att);
					} else {
						System.out.println("A porta range alto e permanece trancada, tente de novo.");
						Thread.sleep(1000);
						System.out.println("Tentativas restantes: " + att);
					}
				} while (resp != 20);

				if (evento == 'n') {
					System.out.println(
							"Eles passam pelo portal e se deparam com um lugar frio, repleto de neve❄️❄️❄️❄️,\n"
									+ "ao olharem para trás, percebem que o portal se fechou, e uma outra porta apareceu,\n"
									+ "porém, agora com uma fechadura.");
					Thread.sleep(4000);
					System.out.println();

					// MONTANHAS
					System.out.println("Pular diálogo? (Y👍/N👎)");
					op = ler.next();
					if (op.equalsIgnoreCase("n") == true) {
						Thread.sleep(5000);
						System.out.println(P1 + " - Nossa, nunca vi isso, será que é real?");
						Thread.sleep(2500);
						System.out.println(P2 + " - Ué, tá com medo agora?");
						Thread.sleep(2500);
						System.out.println(P1 + " - Não, não estou, só confuso, bom, vamos dar uma olhada por aqui.");
						Thread.sleep(2500);
						System.out.println(P2 + " - Ok, eu vou para direita e você para esquerda.");
						Thread.sleep(2500);
						System.out.println(P1 + " - Certo.");
						Thread.sleep(1000);
					}

					System.err.println("Momento de troca de personagem, " + P1 + " no comando.🤘");
					Thread.sleep(1000);
					System.out.println("Você encontra uma caixinha, coberta de neve, nela há um cadeado de senha,\n"
							+ "duro demais para ser quebrado.");
					int op2;
					do {
						System.out.println("Deseja tentar abrir ou levar para " + P2 + "?");
						Thread.sleep(1000);
						System.out.println("1) Levar para " + P2 + ".");
						Thread.sleep(500);
						System.out.println("2) Abrir sozinho.");
						op2 = ler.nextInt();
						if (op2 == 2) {
							System.out.println("Na caixa está escrito: ");
							Thread.sleep(1000);
							System.out.println("A senha é a coordenada da chave.");
							int att2 = 3;
							while (att2 != 0) {
								System.out.println("Qual é a coordenada?");
								ler.next();
								att2--;
								System.out.println("Resposta incorreta.");
								Thread.sleep(1000);
							}
							System.out.println(
									"Sem sucesso, você leva a caixa para " + P2 + ". Por que não fez isso antes? (>ლ)");
							Thread.sleep(2000);
						} else if (op2 == 1) {
							System.out.println("Você leva a caixa para " + P2 + ".");
							Thread.sleep(1000);
						} else {
							System.out.println("Opção inválida, tente novamente.");
						}

					} while (op2 != 1 && op2 != 2);

					System.err.println("Momento de troca de personagens, ambos no comando.🤘🤘");
					Thread.sleep(1000);
					System.out.println(P1 + " - Ei, olha o que eu achei");
					Thread.sleep(1500);
					System.out.println(P2 + " - Hum, é um cofre?");
					Thread.sleep(1500);
					System.out.println(P1 + " - Parece só uma caixa trancada.");
					Thread.sleep(1500);
					System.out.println(P2 + " - Eu olhei pelo chão e achei esses papéis.");
					Thread.sleep(1500);

					System.out.println("Mesmo com neve, você lê algumas palavras:");
					String[] mapas = { 
							"1 - Folha | ", "2 - Chave | ", "3 - Aéreo | ",
							"4 - Porta | ", "5 - Porta | ", "6 - Chave | ",
							"7 - Chave | ", "8 - Ilhas | ", "9 - Ilhas |" };
					for (int i = 0; i < 3; i++) {
						System.out.print(mapas[i]);
						Thread.sleep(1000);
					}
					System.out.println();
					for (int i = 3; i < 6; i++) {
						System.out.print(mapas[i]);
						Thread.sleep(1000);
					}
					System.out.println();
					for (int i = 6; i < 9; i++) {
						System.out.print(mapas[i]);
						Thread.sleep(1000);
					}
					System.out.println();

					System.out.println(P1 + " - Espera um pouco, tem algo aqui embaixo!\n（〇_ｏ）");
					Thread.sleep(2000);
					System.err.println("Dica: 3¹");
					Thread.sleep(1000);
					System.out.println("Qual é a senha?");
					String resp1;
					do {
						resp1 = ler.next();
						System.out.println("Tentando...");
						Thread.sleep(2000);
						if (resp1.equalsIgnoreCase("Chave") == true) {
							System.out.println(
									"Vocês destrancam a caixa, abrem e encontram a chave para sair desse lugar.");
							Thread.sleep(2000);
						} else {
							System.out.println("Nada acontece...");
							Thread.sleep(1000);
							System.out.println("Tente de novo.");
						}
					} while (resp1.equalsIgnoreCase("chave") == false);
					System.out.println(
							"Vocês passam da porta e magicamente voltam para a floresta, porém, agora nas montanhas.");
					Thread.sleep(2000);
					mapa[posicaoY][posicaoX] = " ";
					mapa[posicaoY += 1][posicaoX += 1] = nomeP;
				}
				evento = 'n';
			} else if (mapa[posicaoY][posicaoX] == mapa[4][1] && contEvento == 0) {
				System.out.println("Você vê grandes montanhas na sua frente, porém, sua passagem,\n"
						+ "está bloqueada por toneladas de neve.");
				Thread.sleep(3000);
				mapa[posicaoY][posicaoX] = "M";
				mapa[posicaoY -= 1][posicaoX] = nomeP;
			} else if (mapa[posicaoY][posicaoX] == mapa[4][4] && contEvento == 2) {
				evento = 's';
				System.out.println("Pular diálogo? (Y👍/N👎)");
				op = ler.next();
				if (op.equalsIgnoreCase("n") == true) {
					System.out.println(P1 + " e " + P2
							+ " passam por uma ponte sob um rio, dando direto em uma área pré-histórica,");
					Thread.sleep(2000);
					System.out.println(
							"mais precisamente no período cretáceo. Cercados por árvores gigantes e criaturas dos mais");
					Thread.sleep(2000);
					System.out.println("diversos tipos, precisam achar a Espada Lendária, para derrotarem aquela");
					Thread.sleep(2000);
					System.out.println("estátua gigante e sair dessa floresta.");
					Thread.sleep(2000);
					System.out.println(P2 + " - Que bonito, esse lugar é o melhor!\n(*^▽^*)");
					Thread.sleep(2000);
					System.out.println(P1 + " - Bonito mesmo, mas e essa espada que ele disse?");
					Thread.sleep(2000);
					System.out.println(P2 + " - Vai me dizer que tá com medo agora?");
					Thread.sleep(2000);
					System.out.println(P1 + " - Nunca, para de graça.");
					Thread.sleep(2000);
					System.out.println(P2 + " - Sei, e eu sou o Batman, olha minha máscara.\n( ͡° ͜ʖ ͡°)");
					Thread.sleep(2000);
				}

				// ILHA DOS EXTINTOS
				System.out.println("Eles seguem as trilhas de pedra e grama, quando se deparam com um\n"
						+ "labirinto, dele, conseguem ouvir vários rugidos e grasnados de dentro.");
				Thread.sleep(3000);
				System.out.println("Ao lado, há uma placa, escrito:");
				Thread.sleep(2000);
				System.err.println("Quem ousar passar por este lugar,");
				Thread.sleep(2000);
				System.err.println("Terá de enfrentar as feras que aqui vivem.");
				Thread.sleep(2000);
				System.err.println("Se com êxito puderem fugir, a espada com vocês vai estar,");
				Thread.sleep(2000);
				System.err.println("Caso contrário, rezem para as feras não os devorarem.");
				Thread.sleep(2000);
				System.err.println("O 15 é a chave.");
				Thread.sleep(2000);
				int X = 0, Y = 0;
				int passos = 0;
				String[][] labirinto = { { nomeP, "■", "■", " ", " ", " ", "■" }, { " ", "■", " ", " ", "■", "■", "■" },
						{ " ", " ", " ", "■", " ", " ", " " }, { " ", "■", " ", " ", " ", "■", "E" }, };

				while (labirinto[Y][X] != labirinto[3][6]) {
					System.out.println("     ----LABIRINTO----");
					for (int l = 0; l < 4; l++) {
						for (int c = 0; c < 7; c++) {
							System.out.print(labirinto[l][c] + " ");
						}
						System.out.println();
					}

					System.out.println("LEGENDA:");
					System.out.println("J = Jogadores, E = Espada Lendária");
					System.out.println();
					System.out.println("Para qual lado deseja se mover?");
					System.out.println("1 - Direita");
					System.out.println("2 - Esquerda");
					System.out.println("3 - Cima");
					System.out.println("4 - Baixo");
					System.out.println("Passos: " + passos);
					dir = ler.nextInt();
					switch (dir) {
					case 1:
						if (X + 1 < 7 && labirinto[Y][X + 1] != "■") {
							labirinto[Y][X] = " ";
							labirinto[Y][X += 1] = nomeP;
							passos++;
						} else {
							System.out.println("Você bateu de cara na parede!\n👏👏👏");
							Thread.sleep(1000);
						}
						break;
					case 2:
						if (X - 1 > 0 && labirinto[Y][X - 1] != "■") {

							labirinto[Y][X] = " ";
							labirinto[Y][X -= 1] = nomeP;
							passos++;
						} else {
							System.out.println("Você bateu de cara na parede!\n👏👏👏");
							Thread.sleep(1000);
						}
						break;
					case 3:
						if (Y > 0 && labirinto[Y - 1][X] != "■") {

							labirinto[Y][X] = " ";
							labirinto[Y -= 1][X] = nomeP;
							passos++;
						} else {

							System.out.println("Você bateu de cara na parede!\n👏👏👏");
							Thread.sleep(1000);
						}
						break;
					case 4:
						if (Y + 1 < 4 && labirinto[Y + 1][X] != "■") {

							labirinto[Y][X] = " ";
							labirinto[Y += 1][X] = nomeP;
							passos++;
						} else {

							System.out.println("Você bateu de cara na parede!\n👏👏👏");
							Thread.sleep(1000);
						}
						break;
					default:
						System.out.println("Opção inválida, tente de novo.");
						break;

					}

				}

				if (passos == 15) {

					System.out.println("Vocês pegam a espada, que brilha com o a luz do sol.");
					Thread.sleep(2000);
					System.out.println(P1 + " e " + P2 + " - (♨︎_♨︎) (♨︎_♨︎)");
					Thread.sleep(2000);
					System.out.println("Mas, como felicidade de pobre dura pouco, um Tiranossauro aparece e\n"
							+ "começa a perseguir vocês, CORRAM!!");
					Thread.sleep(3000);
					String T = "(╯▔皿▔)╯", V = "(*Φ皿Φ*)(*Φ皿Φ*)";
					int posicaoT = 0, posicaoV = 2;
					String[] run = { T, "    ", V, "    ", "    ", "■■ ■■", };

					System.out.println("Inesperadamente, contas matemáticas começam a aparecer pelas paredes\n"
							+ "do labirinto, vocês precisam responder corretamente para poder avançar, senão\n"
							+ "aquele dinossauro vai encher a barriga.");
					Thread.sleep(6000);
					int conta;
					int resu;

					// SOMA E SUBTRAÇÃO
					do {

						int num1 = gerar.nextInt(100) + 20;
						int num2 = gerar.nextInt((20) + 10) * 2;
						int num3 = gerar.nextInt((9) + 1) * 2;

						for (int i = 0; i < 6; i++) {
							System.out.print(run[i] + " ");
						}
						System.out.println();
						System.out.println(num1 + " + " + num2 + " - " + num3);
						conta = ler.nextInt();
						resu = num1 + num2 - num3;
						if (posicaoT == posicaoV) {
							System.err.println("O dinossauro come " + P1 + " e " + P2 + ", vocês perderam.");
							Thread.sleep(2000);
							System.err.println("FIM DE JOGO💀💀💀");
							Thread.sleep(1000);
							System.out.println("Pressione enter para recomeçar.");
							ler.next();
							ler.next();
							break;
						} else if (conta == resu) {
							System.out.println("O dinossauro tropeça em uma pedra e cai, dando tempo para fugirem.");
							run[posicaoV] = "    ";
							run[posicaoV += 1] = V;
						} else {
							run[posicaoT] = "    ";
							run[posicaoT++] = T;
							System.out.println("O Tiranossauro se aproxima de vocês, pronto para abocanhar.");
						}
					} while (conta != resu);

					// MULTIPLICAÇÃO
					do {

						if (posicaoT == posicaoV) {
							break;
						}

						int num1 = gerar.nextInt(9) + 1;
						int num2 = gerar.nextInt(9) + 1;
						int num3 = gerar.nextInt(9) + 1;

						for (int i = 0; i < 6; i++) {
							System.out.print(run[i] + " ");
						}

						System.out.println();
						System.out.println(num1 + " x " + num2 + " x " + num3);
						conta = ler.nextInt();
						resu = num1 * num2 * num3;
						run[posicaoT] = "    ";
						run[posicaoT += 1] = T;
						if (conta == resu) {
							System.out.println(
									"O dinossauro bate em uma parede e vocês avançam pelo labirinto, quase lá!");
							run[posicaoV] = "    ";
							run[posicaoV += 1] = V;
							run[posicaoT] = T;
						} else if (posicaoT == posicaoV) {
							System.err.println("O dinossauro come " + P1 + " e " + P2 + ", vocês perderam.");
							Thread.sleep(2000);
							System.err.println("FIM DE JOGO💀💀💀");
							Thread.sleep(1000);
							System.out.println("Pressione enter para recomeçar.");
							ler.next();
							ler.next();
							break;
						} else {
							System.out.println("O Tiranossauro se aproxima de vocês, pronto para abocanhar.");
						}
					} while (conta != resu);

					// DIVISÃO
					do {

						if (posicaoT == posicaoV) {
							break;
						}

						int num1;
						int num3 = 2;

						do {
							num1 = gerar.nextInt(20) + 1;
							if (num1 % 2 == 0) {
								break;
							}
						} while (num1 <= 20);

						for (int i = 0; i < 6; i++) {
							System.out.print(run[i] + " ");
						}

						System.out.println();
						System.out.println(num1 +  " / " + num3);
						conta = ler.nextInt();
						resu = num1 / num3;
						run[posicaoT] = "    ";
						run[posicaoT += 1] = T;
						if (conta == resu) {
							System.out.println(
									"O dinossauro bate em uma parede e vocês avançam pelo labirinto, quase lá!");
							run[posicaoV] = "    ";
							run[posicaoV += 1] = V;
							evento = 'n';
							contEvento++;
						} else if (posicaoT == posicaoV) {
							System.err.println("O dinossauro come " + P1 + " e " + P2 + ", vocês perderam.");
							Thread.sleep(2000);
							System.err.println("FIM DE JOGO💀💀💀");
							Thread.sleep(1000);
							System.out.println("Pressione enter para recomeçar.");
							ler.next();
							ler.next();
							break;
						} else {
							System.out.println("O Tiranossauro se aproxima de vocês, pronto para abocanhar.");
						}
					} while (conta != resu);

				} else {
					System.out.println("Ao chegarem na espada, um Velociraptor os espera e mata vocês.");
					Thread.sleep(500);
					System.err.println("FIM DE JOGO!");
					Thread.sleep(500);
					System.out.println("Pressione Enter para reiniciar.");
					ler.nextLine();
					ler.nextLine();
					mapa[posicaoY][posicaoX] = "I";
					mapa[posicaoY -= 1][posicaoX] = nomeP;
				}
				
			} else if (mapa[posicaoY][posicaoX] == mapa[0][4]) {
				if (contEvento == 3) {
					evento = 's';
					System.out.println(
							"Aqui estão vocês, portando uma espada que mal consegue olhar, muito menos segurarem,");
					Thread.sleep(3500);
					System.out.println(
							"mas, ao chegarem até aqui, vocês se enchem de determinação e coragem para enfrentar a");
					Thread.sleep(3500);
					System.out.println("estátua, então, vão e acabem com ela!");
					Thread.sleep(1500);
					char[] chefe = { '■', '■', '■', '■', '■', '■', '■', '■', '■', '■', '■', '■', '■', '■', '■', '■',
							'■', '■', '■', '■' };
					int vidaChefe, vidaP1 = 10, vidaP2 = 10, atkDuplo = 0, dano = 0;
					System.err.println("👻O PORTADOR DE ALMAS👻");
					for (vidaChefe = 0; vidaChefe < 20; vidaChefe++) { 
						System.err.print(chefe[vidaChefe]);
						Thread.sleep(300);
					}
					System.out.println();
					System.out.println("Vida dos jogadores: " + vidaP1);
					Thread.sleep(1000);
					System.out.println("Sistema de batalha: um dado de 20 lados irá ser rolado,\n"
							+ "de acordo com o número, seu dano ou cura será multiplicado ou dividido por 2.");
					Thread.sleep(3000);
					System.out.println("Sua arma causa 2 empunhada por um jogador, 4 caso empunhada por ambos.");
					Thread.sleep(2500);
					System.out.println("1/2 de dano caso tire 5 ou menos.");
					System.out.println("Dano cheio caso tire entre 6 e 15.");
					System.out.println("Dobro de dano caso tire 16 ou mais.");
					Thread.sleep(3000);
					System.out.println("LUTEM!!⚔️⚔️⚔️⚔️⚔️");
					Thread.sleep(1000);
					int dado, op2 = 0;
					vidaChefe = 19;

					do {
						do {
							System.out.println("Vez de " + P1 );
							Thread.sleep(1000);
							System.out.println("1) Atacar");
							System.out.println("2) Atacar junto com " + P2 );
							System.out.println("3) Curar");
							op2 = ler.nextInt();

							// ATACAR
							if (op2 == 1) {
								System.out.println("Rolando dado...");
								Thread.sleep(2000);
								System.out.println(dado = gerar.nextInt(20) + 1);

								if (dado <= 5) {
									dano += 1;
									vidaChefe -= dano;
								} else if (dado >= 6 && dado <= 15) {
									dano += 2;
									vidaChefe -= dano;
								} else if (dado >= 16) {
									System.out.println("ACERTO CRÍTICO!!!");
									dano += 4;
									vidaChefe -= dano;
								}

								if (vidaChefe <= 0) {
									vidaChefe = 0;
									System.out.println(P1
											+ " dá o golpe final no Portador de Almas, matando-o e liberando\n"
											+ "a passagem para irem embora. Enquanto passam pelo portão, observam uma caixa\n"
											+ "repleta de ouro e joias, tão brilhantes quanto o sol.");
									System.out.println("VOCÊS CONSEGUIRAM!!!!!!!!!");
									System.out.println("👏👏👏👏👏👏👏👏👏👏👏👏👏👏👏");
									break;
								} else {
									System.err.println("👻O PORTADOR DE ALMAS👻");
									for (int i = 0; i <= vidaChefe; i++) {
										System.err.print(chefe[vidaChefe]);
									}
									
								}
								System.out.println();
							} 
							// ATACAR JUNTOS
							else if (op2 == 2) {
								if (atkDuplo == 0) {
									atkDuplo++;
									System.out.println("Rolando dado...");
									Thread.sleep(2000);
									System.out.println(dado = gerar.nextInt(20) + 1);

									if (dado <= 5) {
										dano += 2;
										vidaChefe -= dano;
									} else if (dado >= 6 && dado <= 15) {
										dano += 4;
										vidaChefe -= dano;
									} else if (dado >= 16) {
										System.out.println("ACERTO CRÍTICO!!!");
										dano += 8;
										vidaChefe -= dano;
									}

									if (vidaChefe <= 0) {
										vidaChefe = 0;
										System.out.println(P1 + " e " + P2
												+ " finalizam o Portador de Almas, matando-o e liberando\n"
												+ "a passagem para irem embora. Enquanto passam pelo portão, observam uma caixa\n"
												+ "repleta de ouro e joias, tão brilhantes quanto o sol.");
										System.out.println("VOCÊS CONSEGUIRAM!!!!!!!!!");
										System.out.println("👏👏👏👏👏👏👏👏👏👏👏👏👏👏👏");
										break;
									} else {
										System.err.println("👻O PORTADOR DE ALMAS👻");
										for (int i = 0; i <= vidaChefe; i++) {
											System.err.print(chefe[vidaChefe]);
										}
										System.out.println();
									}
								} else {
									System.out.println(P2 + " está cansado demais para atacar junto.");
									atkDuplo--;
									Thread.sleep(2000);
								}
							}
							// CURAR
							else if (op2 == 3) {
								if (vidaP2 == 10) {
									System.out.println(P2 + " já está muito bem de saúde.");
								} else {
									System.out.println("Rolando dado...");
									Thread.sleep(2000);
									System.out.println(dado = gerar.nextInt(20) + 1);

									if (dado <= 5) {
										System.out.println("Você se embaralha todo e não consegue curar " + P2);

									} else if (dado >= 6 && dado <= 15) {
										System.out.println("Você cura 1 de vida de " + P2);
										vidaP1 += 1;
									} else if (dado >= 16) {
										System.out.println("Você trata ele tão bem que cura 2 de vida de " + P2);
										vidaP1 += 2;
									}
								}
							} else {
								System.out.println("Opção inválida, tente de novo.");
							}
						} while (op2 != 1 && op2 != 2 && op2 != 3);

						do {
							System.out.println("Vez de " + P2 );
							Thread.sleep(1000);
							System.out.println("1) Atacar");
							System.out.println("2) Atacar junto com " + P1 );
							System.out.println("3) Curar");
							op2 = ler.nextInt();

							// ATACAR
							if (op2 == 1) {
								System.out.println("Rolando dado...");
								Thread.sleep(2000);
								System.out.println(dado = gerar.nextInt(20) + 1);

								if (dado <= 5) {
									dano += 1;
									vidaChefe -= dano;
								} else if (dado >= 6 && dado <= 15) {
									dano += 2;
									vidaChefe -= dano;
								} else if (dado >= 16) {
									System.out.println("ACERTO CRÍTICO!!!");
									dano += 4;
									vidaChefe -= dano;
								}

								if (vidaChefe <= 0) {
									vidaChefe = 0;
									System.out.println(P2
											+ " dá o golpe final no Portador de Almas, matando-o e liberando\n"
											+ "a passagem para irem embora. Enquanto passam pelo portão, observam uma caixa\n"
											+ "repleta de ouro e joias, tão brilhantes quanto o sol.");
									System.out.println("VOCÊS CONSEGUIRAM!!!!!!!!!");
									System.out.println("👏👏👏👏👏👏👏👏👏👏👏👏👏👏👏");
									break;
								} else {
									System.err.println("👻O PORTADOR DE ALMAS👻");
									for (int i = 0; i <= vidaChefe; i++) {
										System.err.print(chefe[vidaChefe]);
									}
									
								}
								System.out.println();
								
							} 
							// ATACAR JUNTOS
							else if (op2 == 2) {
								if (atkDuplo == 0) {
									atkDuplo++;
									System.out.println("Rolando dado...");
									Thread.sleep(2000);
									System.out.println(dado = gerar.nextInt(20) + 1);

									if (dado <= 5) {
										dano += 2;
										vidaChefe -= dano;
									} else if (dado >= 6 && dado <= 15) {
										dano += 4;
										vidaChefe -= dano;
									} else if (dado >= 16) {
										System.out.println("ACERTO CRÍTICO!!!");
										dano += 8;
										vidaChefe -= dano;
									}

									if (vidaChefe <= 0) {
										vidaChefe = 0;
										System.out.println(P2 + " e " + P1
												+ " finalizam o Portador de Almas, matando-o e liberando\n"
												+ "a passagem para irem embora. Enquanto passam pelo portão, observam uma caixa\n"
												+ "repleta de ouro e joias, tão brilhantes quanto o sol.");
										System.out.println("VOCÊS CONSEGUIRAM!!!!!!!!!");
										System.out.println("👏👏👏👏👏👏👏👏👏👏👏👏👏👏👏");
										break;
									} else {
										System.err.println("👻O PORTADOR DE ALMAS👻");
										for (int i = 0; i <= vidaChefe; i++) {
											System.err.print(chefe[vidaChefe]);
										}
										
									}
									System.out.println();
								} else {
									System.out.println(P2 + " está cansado demais para atacar junto.");
									atkDuplo--;
									Thread.sleep(2000);
								}
							}
							// CURAR
							else if (op2 == 3) {
								if (vidaP2 == 10) {
									System.out.println(P1 + " já está muito bem de saúde.");
								} else {
									System.out.println("Rolando dado...");
									Thread.sleep(2000);
									System.out.println(dado = gerar.nextInt(20) + 1);

									if (dado <= 5) {
										System.out.println("Você se embaralha todo e não consegue curar " + P1);

									} else if (dado >= 6 && dado <= 15) {
										System.out.println("Você cura 1 de vida de " + P1);
										vidaP1 += 1;
									} else if (dado >= 16) {
										System.out.println("Você trata ele tão bem que cura 2 de vida de " + P1);
										vidaP1 += 2;
									}
								}
							} else {
								System.out.println("Opção inválida, tente de novo.");
							}
						} while (op2 != 1 && op2 != 2 && op2 != 3);
						if (vidaChefe == 0) {
							break;
						}

						// PORTADOR
						System.out.println("Vez do Portador de Almas.");
						System.out.println("Rolando dado...");
						Thread.sleep(2000);
						System.out.println(dado = gerar.nextInt(20) + 1);
						if (dado <= 5) {
							vidaP1 -= 1;
						} else if (dado >= 6 && dado <= 15) {
							vidaP1 -= 2;
						} else if (dado >= 16) {
							System.out.println("ACERTO CRÍTICO!!!");
							vidaP1 -= 4;
						}

						if (vidaP1 <= 0 || vidaP2 <= 0) {
							System.out.println("O Portador elimina vocês, acabando com a jornada." );
							System.err.println("FIM DE JOGO💀💀💀");
							System.out.println("Pressione Enter para recomeçar.");
							ler.next();
							ler.next();
							evento = 'n';
						} else {
							System.out.println("Suas vidas: " + vidaP1);
							}
						
					} while (vidaP1 > 0 && vidaP2 > 0);

				} else if (contEvento == 1) {
					if (nome == 's') {
						System.out.println(
								"Vocês se deparam com uma grande estátua, bloqueando o portão da saída deste lugar:");
						Thread.sleep(2000);
						System.err.println("O Portador de Almas - Quem ousa invadir as terras sob o meu domínio?");
						Thread.sleep(2500);
						System.out.println(P1 + " - O QUE É ISSO?!\n(*Φ皿Φ*)");
						Thread.sleep(2000);
						System.out.println(P2 + " - EU QUE TE PERGUNTO!\n(O▃▃O)");
						Thread.sleep(2000);
						System.err.println(
								"O Portador de Almas - Respondam minha pergunta, o que vocês, meros mortais, fazem neste reino?");
						Thread.sleep(3000);
						System.out.println(P2 + " - Nós viemos por causa da recompensa, não queremos briga.");
						Thread.sleep(2000);
						System.out.println(P1 + " - Não mata a gente (┬┬﹏┬┬)🙏");
						Thread.sleep(2000);
						System.out.println(P2 + " - Para de chorar, achei que não tivesse medo.");
						Thread.sleep(2000);
						System.err.println(
								"O Portador de Almas - Calem-se, eu não vou tolerar essa insolência por nem mais um segundo.");
						Thread.sleep(3000);
						System.err.println(
								"O Portador de Almas - Sumam daqui, só voltem quando portarem a Espada Lendária.");
						Thread.sleep(2000);
						System.out.println(P1 + " e " + P2 + " - (⊙ˍ⊙)👍 (⊙ˍ⊙)👍");
						Thread.sleep(2000);
						System.out.println("Vocês ouvem um grande barulho de árvores se movendo,\n"
								+ "ao olharem para trás veem que as árvores abriram um caminho,\n"
								+ "revelando uma passagem para uma terra laranja, o que será?");
						Thread.sleep(4000);
						contEvento++;
						mapa[posicaoY][posicaoX] = "P";
						mapa[posicaoY += 1][posicaoX] = nomeP;
						mapa[3][4] = " ";
						mapa[2][3] = "■";

					} else {

						System.out.println(
								"Vocês se deparam com uma grande estátua, bloqueando o portão da saída deste lugar:");
						Thread.sleep(2000);
						System.err.println("??? - Quem ousa invadir as terras sob o meu domínio?");
						Thread.sleep(2500);
						System.out.println(P1 + " - O QUE É ISSO?!\n(*Φ皿Φ*)");
						Thread.sleep(2000);
						System.out.println(P2 + " - EU QUE TE PERGUNTO!\n(O▃▃O)");
						Thread.sleep(2000);
						System.err.println(
								"??? - Respondam minha pergunta, o que vocês, meros mortais, fazem neste reino?");
						Thread.sleep(3000);
						System.out.println(P2 + " - Nós viemos por causa da recompensa, não queremos briga.");
						Thread.sleep(2000);
						System.out.println(P1 + " - Não mata a gente (┬┬﹏┬┬)🙏");
						Thread.sleep(2000);
						System.out.println(P2 + " - Para de chorar, achei que não tivesse medo.");
						Thread.sleep(2000);
						System.err
								.println("??? - Calem-se, eu não vou tolerar essa insolência por nem mais um segundo.");
						Thread.sleep(3000);
						System.err.println("??? - Sumam daqui, só voltem quando portarem a Espada Lendária.");
						Thread.sleep(2000);
						System.out.println(P1 + " e " + P2 + " - (⊙ˍ⊙)👍 (⊙ˍ⊙)👍");
						Thread.sleep(2000);
						System.out.println("Vocês ouvem um grande barulho de árvores se movendo,\n"
								+ "ao olharem para trás veem que as árvores abriram um caminho,\n"
								+ "revelando uma passagem para uma terra laranja, o que será?");
						Thread.sleep(4000);
						contEvento++;
						mapa[posicaoY][posicaoX] = "P";
						mapa[posicaoY += 1][posicaoX] = nomeP;
						mapa[3][4] = " ";
						mapa[2][3] = "■";

					}
				} else if (contEvento == 0) {
					System.out.println("Vocês encontram um grande portão, protegido por uma,");
					Thread.sleep(2500);
					System.out.println("estátua enorme, com vários desenhos em seus braços.");
					Thread.sleep(2500);
					System.out.println("Ao se aproximarem, veem no pé da estátua uma placa:");
					Thread.sleep(2500);
					System.out.println("Aqui jaz O Portador de Almas, Poderoso Rei da Floresta Morta.");
					Thread.sleep(2000);
					System.out.println("Acima da lápide, existe um pequeno papel, com uma casa, uma montanha,\n"
							+ "um dinossauro e um grande portão. Sem entenderem, vocês voltam para a floresta.");
					Thread.sleep(4000);
					mapa[posicaoY][posicaoX] = "P";
					mapa[posicaoY += 1][posicaoX] = nomeP;
					nome = 's';
				} else {
					System.err.println("Só voltem quando possuírem a Espada Lendária.");
					mapa[posicaoY][posicaoX] = "P";
					mapa[posicaoY += 1][posicaoX] = nomeP;
				}
			}

			if (evento == 'n') {

				System.out.println("         ----Mapa----");

				for (int l = 0; l < 5; l++) {
					for (int c = 0; c < 5; c++) {
						System.out.print(mapa[l][c] + " ");
					}
					System.out.println();
				}
				System.out.println("LEGENDA:");
				System.out.println("J = Jogadores, C = Casa dos Portais, M = Montanhas Escuras, "
						+ "P = Portão das Almas Perdidas, " + "I = Ilha dos Extintos, ■ = Floresta.");

			}

		} while (evento == 'n');

		ler.close();
	}

}
