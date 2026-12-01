package engine;

import java.util.List;
import java.util.Scanner;

import bot.BotAleatoire;
import bot.JoueurHumainConsole;
import model.Joueur;

public class Main {
	public static void main(String[] args) throws Exception {

		Scanner scanner = new Scanner(System.in);

		// Choix des noms pour les bots
		String[] pseudosBot = new String[4];
		int[] selectedNames = random.randomSample(4, 0, Joueur.TROMBINOSCOPE.length);
		for (int i = 0; i < pseudosBot.length; i++)
			pseudosBot[i] = Joueur.TROMBINOSCOPE[selectedNames[i]];

		// Ajout des joueurs (manuel) ----------

		for (int i = 0; i < 2; i++) {
			moteurDeJeu.ajouterParticipant(pseudosBot[i], new BotAleatoire(random));
		}

		// Ajout d'un joueur humain

		moteurDeJeu.ajouterParticipant("Louis", new JoueurHumainConsole(scanner, List.of(affichageConsole)));

		moteurDeJeu.ajouterParticipant("Baobab", new JoueurHumainConsole(scanner, List.of(affichageConsole)));

		// ------------------------------------

		moteurDeJeu.lancerPartie();

		scanner.close();
	}
}
