package engine;

import java.util.List;
import java.util.Scanner;

import bot.BotAleatoire;
import bot.JoueurHumainConsole;
import model.Joueur;
import ui.AffichageConsole;
import ui.StringFormat;

public class Main {
	public static void main(String[] args) throws Exception {
		Aleatoire random = new Aleatoire();
		Moteur moteurDeJeu = new Moteur(random);

		Scanner scanner = new Scanner(System.in);

		// Ajout des observateurs

		AffichageConsole affichageConsole = new AffichageConsole(scanner);
		moteurDeJeu.attacher(affichageConsole);

		// Choix des noms pour les bots
		String[] pseudosBot = new String[4];
		int[] selectedNames = random.randomSample(4, 0, Joueur.TROMBINOSCOPE.length);
		for (int i = 0; i < pseudosBot.length; i++)
			pseudosBot[i] = Joueur.TROMBINOSCOPE[selectedNames[i]];

		// Ajout des joueurs (manuel) ----------

		for (int i = 0; i < 3; i++) { // Type du joueur à modifier pour suivre les
			// paramètres de la partie (bot ou joueur physique)
			moteurDeJeu.ajouterParticipant(pseudosBot[i], new BotAleatoire(random));
		}

		// Ajout d'un joueur humain
		// moteurDeJeu.ajouterParticipant("Aya", new JoueurHumainConsole(scanner,
		// List.of(affichageConsole)));

		moteurDeJeu.ajouterParticipant("Louis", new JoueurHumainConsole(scanner, List.of(affichageConsole)));

		// ------------------------------------

		Joueur[] gagnants = moteurDeJeu.lancerPartie();

		System.out.println(StringFormat
				.emph("Les gagnants sont ... " + gagnants[0].getName() + " et " + gagnants[1].getName() + " !"));

		scanner.close();
	}
}
