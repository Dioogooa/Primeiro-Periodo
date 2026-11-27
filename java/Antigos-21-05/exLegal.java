import java.util.Scanner;

public class exLegal {
	public static void main(String[] args) {
		Scanner d = new Scanner(System.in);
		String sheldon, raj, msg = " ";
		System.out.println("pedra-papel-tesoura-lagarto-spock\n");
		System.out.println("Sheldon, qual sua jogada? ");
		sheldon = d.nextLine();
		System.out.println("Raj, qual sua jogada? ");
		raj = d.nextLine();
		if (sheldon.equals("tesoura")) {
			if (raj.equals("papel") || raj.equals("lagarto")) {
				msg = "S";
			} else 
				if (raj.equals("spock") || raj.equals("pedra")) {
				msg ="R";
			} else {
				msg = "E";
			}
		} else
			if (sheldon.equals("pedra")) {
				if (raj.equals("tesoura") || raj.equals("lagarto")) {
					msg = "S";
				} else
					if (raj.equals("papel") || raj.equals("spock")) {
						msg = "R";
					} else {
						msg = "E";
					}
			} else 
				if (sheldon.equals("papel")) {
					if (raj.equals("pedra") || raj.equals("spock")) {
						msg = "S";
					} else
						if (raj.equals("tesoura") || raj.equals("lagarto")) {
							msg = "R";
						} else {
							msg = "E";
						}
				} else
					if (sheldon.equals("lagarto")) {
						if (raj.equals("spock") || raj.equals("papel")) {
							msg = "S";
						} else
							if (raj.equals("pedra") || raj.equals("tesoura")) {
								msg = "R";
							} else {
								msg = "E" ;
							}
					} else
						if (sheldon.equals("spock")) {
							if (raj.equals("tesoura") || raj.equals("pedra")) {
								msg = "S";
							} else
								if (raj.equals("lagarto") || raj.equals("papel")) {
									msg = "R";
								} else {
									msg = "E";
								}
						} else 
							if (sheldon.equals("lagarto")) {
								if (raj.equals("spock") || raj.equals("papel")) {
									msg = "S";
								} else
									if (raj.equals("pedra") || raj.equals("tesoura")) {
										msg = "R";
									} else {
										msg = "E";
									}
							}
			if (msg.equals("S")) {
				msg = "Bazinga!";
			} else
				if (msg.equals("R")) {
					msg = "Raj trapaceou!";
				} else {
					msg = "De novo!";
				}
		System.out.println(msg);		
	}
}