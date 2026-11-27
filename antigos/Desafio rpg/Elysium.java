import java.util.Scanner;

public class Elysium {
    public static void main(String[] args) {
        Scanner d = new Scanner(System.in);
		//var
		int hp, arma, acao;
		String monstro = "";
		//entrada de dados
		System.out.print("Quanto de vida o mob tera (1-50): ");
		hp = d.nextInt();
		if (hp>0 && hp<5) {
			monstro = "Goblin";
		} else if (hp>=5 && hp<10) {
			monstro = "Aranha Gigante";
		} else if (hp>=10 && hp<15) {
			monstro = "Troll";
		} else if (hp>=15 && hp<20) {
			monstro = "Orc furioso";
		} else if (hp>=20 && hp<25) {
			monstro = "Minotauro";
		} else if (hp>=25 && hp<30) {
			monstro = "Gigante de Fogo";
		} else if (hp>=30 && hp<35) {
			monstro = "Cavaleiro Negro";
		} else if (hp>=35 && hp<40) {
			monstro = "Demononio Superior";
		} else if (hp>=40 && hp<45) {
			monstro = "Dragão Verde";
		} else if (hp>=45 && hp<=50) {
			monstro = "BOSS: Elysium o Destruidor";
		} else {
			System.out.println("Escolha de HP INVALIDA");
		}
		
		
		if (hp>0 && hp<=50) {
			System.out.println("Bem vindo a Aventura no Reino de Elysium!");
			System.out.println("\nEscolha sua arma: \n1.Espada \n2.Arco \n3.Mace ");
			System.out.print("Escolha o numero da sua arma: ");
			arma = d.nextInt();
			if (arma == 1 ) {
				System.out.println("Voce escolheu a Espada! ");
			} else if (arma == 2 ) {
				System.out.println("Voce escolheu o Arco! ");
			} else if (arma == 3 ) {
				System.out.println("Voce escolheu a Mace! ");
			} else {
				System.out.println("ESCOLHA INVALIDA! ");
			}
			System.out.println("Agora, voce esta prestes a enfrentar um "+monstro);
			System.out.println("\nEscolha sua acao: \n1.Atacar \n2.Defender \n3.Fugir ");
			System.out.print("Digite o numero da sua acao: ");
			acao = d.nextInt();
			if (acao == 1 || acao == 2 || acao == 3) {
				if (acao == 1 && hp < 20 && arma == 1) {
					System.out.println("Voce ataca com a espada e tem sucesso "+monstro+" derrotado!");
					System.out.println("Voce ganha um item raro! \nFim da batalha. Parabens campeao!!");
				} else if (acao == 1 && hp < 20 && arma == 2) {
					System.out.println("Voce dispara o arco e tem acerta em cheio " +monstro+" derrotado!");
					System.out.println("Voce ganha um item raro! \nFim da batalha. Parabens campeao!!");
				} else if (acao == 1 && hp < 20 && arma == 3) {
					System.out.println("Voce ataca com a sua Mace gigante e acerta " +monstro+ " derrotado!");
					System.out.println("Voce ganha um item raro! \nFim da batalha. Parabens campeao!!");
				} else if (acao == 1 && hp > 20) {
					System.out.println("Voce ataca o monstro e nao tem forca o sufiente, monstro te abate ");
					System.out.println("Voce foi derrotado \nVolte para vila e descanse");
				}
				if (acao == 2 && arma == 1) {
					System.out.println("Voce defende ferozmente com seu escudo e o monstro fica atordoado!");
					System.out.println("Voce volta para vila como campeao mas seu o item raro");
				} else if (acao == 2 && arma == 2) {
					System.out.println("Voce tenta defender com arco e acaba sendo partido no meio");
					System.out.println("Voce foi derrotado, Volte para vila para descansar");
				} else if (acao == 2 && arma == 3) {
					System.out.println("Voce defende com sua mace e ricocheteia o ataque do mosntro o derrotando!");
					System.out.println("Voce ganha um item raro! \nFim da batalha, parabens campeao!!");
				}
				if (acao == 3 && arma == 1) {
					System.out.println("Voce tente fugir e o monstro acerta seu escudo, porem voce tem sucesso!");
					System.out.println("Perdeu experierencia e seu escudo, porem volta com vida para vila");
				} else if (acao == 3 && arma == 2) {
					System.out.println("Voce e agil e tem sucesso na fuga, o monstro se quer te viu passar entre as pernas dele");
					System.out.println("Volta para vila sem experiencia, porem sao e salvo e sem sequer um arranhao!");
				} else if (acao == 3 && arma == 3) {
					System.out.println("Voce tenta fugir porem a mace e muito pesada, voce acaba sendo esmagado pelo mosntro");
					System.out.println("Voce foi derrotado! \nVolte para vila para se recuperar!");
				}
			} else {
				System.out.println("Escolha de acao INVALIDA");
			}
		} 
	}
}