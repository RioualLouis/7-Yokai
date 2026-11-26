package engine;

import java.util.Scanner;

import bot.BotAleatoire;
import bot.JoueurHumainConsole;
import model.Joueur;
import ui.AffichageConsole;

public class Main {
	public static void main(String[] args) throws Exception {
		Aleatoire random = new Aleatoire(4);
		Moteur moteurDeJeu = new Moteur(random);

		Scanner scanner = new Scanner(System.in);

		String[] pseudosBot = new String[4];
		int[] selectedNames = random.randomSample(4, 0, Joueur.TROMBINOSCOPE.length);
		for (int i = 0; i < pseudosBot.length; i++)
			pseudosBot[i] = Joueur.TROMBINOSCOPE[selectedNames[i]];

		/*
		 * for (int i = 0; i < 3; i++) { // Type du joueur à modifier pour suivre les
		 * paramètres de la partie (bot ou // joueur physique)
		 * moteurDeJeu.ajouterParticipant(pseudosBot[i], new BotAleatoire(random)); }
		 */

		// Ajout d'un joueur humain
		moteurDeJeu.ajouterParticipant("Aya", new JoueurHumainConsole(scanner));

		moteurDeJeu.ajouterParticipant("Louis", new JoueurHumainConsole(scanner));

		moteurDeJeu.ajouterParticipant(pseudosBot[0], new BotAleatoire(random));

		moteurDeJeu.ajouterParticipant(pseudosBot[1], new BotAleatoire(random));

		// Ajout des observateurs
		AffichageConsole affichageConsole = new AffichageConsole();
		// moteurDeJeu.attacher(affichageConsole);

		Joueur[] gagnants = moteurDeJeu.lancerPartie();

		System.out.println(
				"Les gagnants sont ... Joueur " + gagnants[0].getName() + " et Joueur " + gagnants[1].getName());

		scanner.close();
	}
}
