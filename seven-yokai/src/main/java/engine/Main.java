package engine;

import java.util.List;
import java.util.Scanner;

import engine.FabriqueStrategie.TypeJoueur;

public class Main {
	public static void main(String[] args) throws Exception {

		Scanner scanner = new Scanner(System.in);

		Moteur moteur = FabriquePartie.creer(new TypeJoueur[] { TypeJoueur.HUMAIN, TypeJoueur.HUMAIN,
				TypeJoueur.BOT_ALEATOIRE, TypeJoueur.BOT_ALEATOIRE }, List.of("Kiwi", "Princess"), scanner);

		moteur.lancerPartie();

		scanner.close();
	}
}
