package engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import engine.FabriqueStrategie.TypeJoueur;
import model.Joueur;
import ui.AffichageConsole;
import ui.ObservateurPartie;

public class FabriquePartie {
	public static Moteur creer(TypeJoueur[] lobby, List<String> pseudos, Scanner scanner, long seed) {
		int nbHumains = (int) Arrays.stream(lobby).filter(TypeJoueur.HUMAIN::equals).count();

		// Vérification de la cohérence des informations
		if (pseudos.size() != nbHumains)
			throw new IllegalArgumentException(
					"Nombre de pseudos donné incohérent (expected " + nbHumains + ", was " + pseudos.size() + ")");

		// Création des éléments nécessaire à un partie
		Aleatoire random = (seed == -1) ? new Aleatoire() : new Aleatoire(seed);
		Moteur moteurDeJeu = new Moteur(random);

		// Ajout des observateurs
		List<ObservateurPartie> observeurs = new ArrayList<ObservateurPartie>();
		observeurs.add(new AffichageConsole(scanner));
		for (ObservateurPartie op : observeurs)
			moteurDeJeu.attacher(op);

		// Séléction des noms pour les bots
		int nbBots = 4 - nbHumains;
		List<String> pseudosBot = new ArrayList<String>();
		int[] selectedNames = random.randomSample(nbBots, 0, Joueur.TROMBINOSCOPE.length);
		for (int i = 0; i < nbBots; i++)
			pseudosBot.add(Joueur.TROMBINOSCOPE[selectedNames[i]]);

		// Initialisation de la fabrique de joueurs
		FabriqueStrategie fabrique = new FabriqueStrategie(random, scanner, observeurs);

		// Ajout des joueurs dans la partie
		// Utilisation d'itérateurs pour parcourirles noms dans l'ordre
		Iterator<String> pHumains = pseudos.iterator();
		Iterator<String> pBots = pseudosBot.iterator();

		for (TypeJoueur type : lobby) {
			String pseudo = (type == TypeJoueur.HUMAIN) ? pHumains.next() : pBots.next();
			moteurDeJeu.ajouterParticipant(pseudo, fabrique.creer(type));
		}

		return moteurDeJeu;
	}

	public static Moteur creer(TypeJoueur[] lobby, List<String> pseudos, Scanner scanner) {
		return creer(lobby, pseudos, scanner, -1);
	}
}
