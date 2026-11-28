package ui;

import java.util.Scanner;

import bot.JoueurHumainConsole;
import engine.Aleatoire;
import engine.VueJoueur;
import engine.VueJoueur.CartePosee;
import model.Carte;
import model.Equipe;
import model.Famille;
import model.Strategie;

public class AffichageConsole implements ObservateurPartie {
	private Scanner scanner;

	public AffichageConsole(Scanner s) {
		this.scanner = s;
	}

	/*
	 * ! \brief Affiche le joueur gagnant du pli dans la console.
	 * 
	 * \param joueur Joueur gagnant du pli.
	 */
	@Override
	public void pliRemporte(VueJoueur vueFinale, int idVainqueur) {

		clearConsole();

		System.out.println("\n--- Pli Terminé - (Atout " + vueFinale.valeurAtout() + " "
				+ StringFormat.famille(vueFinale.couleurAtout())
				+ ") ------------------------------------------------------");
		for (CartePosee carte : vueFinale.pliCourant()) {
			String joueur = vueFinale.noms().get(carte.idJoueur());

			System.out.println("\t" + StringFormat.joueur(joueur, 0) + StringFormat.std(" joue la carte ")
					+ carte.carte().num() + " " + StringFormat.famille(carte.carte().famille()));
		}

		System.out.println("\n" + StringFormat.emph(vueFinale.noms().get(idVainqueur) + " remporte le pli !\n"));

		attente();
	}

	/*
	 * ! \brief Affiche la fin de la manche dans la console.
	 */
	@Override
	public void mancheRemportee(Equipe gagnants) {
		System.out.println(StringFormat.emph("== Manche terminée ==\n"));

		System.out.println("L'équipe de " + StringFormat.joueur(gagnants.getSlot1().getName(), 0) + " et "
				+ StringFormat.joueur(gagnants.getSlot2().getName(), 0) + " Remportent la manche !\n");

		attente();
	}

	/*
	 * ! \brief Affiche les informations nécessaires au joueur pour la phase
	 * d'échange.
	 * 
	 * \param vue Vue du joueur dont c'est le tour.
	 */
	@Override
	public void echangeDebute(VueJoueur vue) {
		// Attente du joueur avant d'afficher ses informations.
		attenteJoueur(vue.noms().get(vue.idJoueur()), vue.typeJoueur());

		clearConsole();

		System.out.println(StringFormat.std("Tour de " + vue.noms().get(vue.idJoueur())));
		System.out.println(StringFormat.emph(" --- Phase d'échange - ") + "(Atout " + vue.valeurAtout() + " "
				+ StringFormat.famille(vue.couleurAtout()) + ")"
				+ StringFormat.emph(" ------------------------------------------"));
		System.out.println("  _ _ _  " + StringFormat.std("Indices des trois cartes à échanger.\t") + "  r  "
				+ StringFormat.std("Répartition des cartes par couleur\t"));

		afficherMain(vue);

		System.out.print(">> ");
	}

	/*
	 * ! \brief Affiche les informations nécessaires au joueur pour la phase
	 * d'échange.
	 * 
	 * \param vue Vue du joueur ayant récupéré des cartes. \param
	 * indicesNouvellesCartes Indices de ses nouvelles cartes.
	 */
	@Override
	public void echangeTermine(VueJoueur vue, Carte[] nouvellesCartes) {
		// Attente du joueur avant d'afficher ses informations.
		attenteJoueur(vue.noms().get(vue.idJoueur()), vue.typeJoueur());

		clearConsole();

		System.out.println(StringFormat.std("Tour de " + vue.noms().get(vue.idJoueur())));
		System.out.println(" --- Résultat de l'échange -----------------------------------------------------");
		afficherMain(vue);
		System.out.println("-------- Cartes récupérées -------- ");
		for (Carte carte : nouvellesCartes) {
			System.out.print("\t" + carte.num() + " " + StringFormat.famille(carte.famille()));
		}

		System.out.println();
		attente(vue.typeJoueur());

		clearConsole();
	}

	/*
	 * ! \brief Affiche les informations nécessaires au joueur pendant son tour de
	 * jeu.
	 */
	@Override
	public void tourDebute(VueJoueur vue) {
		int manchesEquipe = vue.scoreEquipe().nbManches();
		int manchesAdverses = vue.scoreAdverse().nbManches();

		int plisEquipe = vue.scoreEquipe().nbPlis();
		int plisAdverses = vue.scoreAdverse().nbPlis();

		int bossEquipe = vue.scoreEquipe().nbBoss();
		int bossAdverses = vue.scoreAdverse().nbBoss();

		// Attente du joueur avant d'afficher ses informations.
		attenteJoueur(vue.noms().get(vue.idJoueur()), vue.typeJoueur());

		clearConsole();

		afficherPliEnCours(vue);

		System.out.println(StringFormat.std("Tour de " + vue.noms().get(vue.idJoueur())));
		System.out.println(StringFormat.emph(
				" --- Tour de jeu - (Manches : " + manchesEquipe + "|" + manchesAdverses + " ; Plis : " + plisEquipe
						+ "|" + plisAdverses + " ; Boss : " + bossEquipe + "|" + bossAdverses + ") --------"));
		System.out.println("  _  " + StringFormat.std("Indice de la carte à jouer\t") + "  r  "
				+ StringFormat.std("Répartition des cartes par couleur\t"));

		afficherMain(vue);
		afficherCartesJouables(vue);

		System.out.print(">> ");
	}

	/*
	 * ! \brief Permet à l'observateur de réaliser une action lorsque la grille de
	 * répartition des cartes est demandée.
	 */
	public void grilleCartesDemandee() {
		System.out.println("       1  2  3  4  5  6  7  8  9 10 11 12 13");
		System.out.println(StringFormat.famille(Famille.VERT) + "   " + StringFormat.famille("+", Famille.VERT) + "  "
				+ StringFormat.famille("+", Famille.VERT) + "  " + StringFormat.famille("+", Famille.VERT) + "  "
				+ StringFormat.famille("+", Famille.VERT) + "  " + StringFormat.famille("+", Famille.VERT) + "  "
				+ StringFormat.famille("+", Famille.VERT) + "  " + StringFormat.famille("+", Famille.VERT)
				+ "  -  -  -  -  -  -");
		System.out.println(StringFormat.famille(Famille.GRIS) + "   -  " + StringFormat.famille("+", Famille.GRIS)
				+ "  " + StringFormat.famille("+", Famille.GRIS) + "  " + StringFormat.famille("+", Famille.GRIS) + "  "
				+ StringFormat.famille("+", Famille.GRIS) + "  " + StringFormat.famille("+", Famille.GRIS) + "  "
				+ StringFormat.famille("+", Famille.GRIS) + "  " + StringFormat.famille("+", Famille.GRIS)
				+ "  -  -  -  -  -");
		System.out.println(StringFormat.famille(Famille.ROSE) + "   -  -  " + StringFormat.famille("+", Famille.ROSE)
				+ "  " + StringFormat.famille("+", Famille.ROSE) + "  " + StringFormat.famille("+", Famille.ROSE) + "  "
				+ StringFormat.famille("+", Famille.ROSE) + "  " + StringFormat.famille("+", Famille.ROSE) + "  "
				+ StringFormat.famille("+", Famille.ROSE) + "  " + StringFormat.famille("+", Famille.ROSE)
				+ "  -  -  -  -");
		System.out.println(StringFormat.famille(Famille.JAUNE) + "  -  -  -  "
				+ StringFormat.famille("+", Famille.JAUNE) + "  " + StringFormat.famille("+", Famille.JAUNE) + "  "
				+ StringFormat.famille("+", Famille.JAUNE) + "  " + StringFormat.famille("+", Famille.JAUNE) + "  "
				+ StringFormat.famille("+", Famille.JAUNE) + "  " + StringFormat.famille("+", Famille.JAUNE) + "  "
				+ StringFormat.famille("+", Famille.JAUNE) + "  -  -  -");
		System.out.println(StringFormat.famille(Famille.VIOLET) + " -  -  -  -  "
				+ StringFormat.famille("+", Famille.VIOLET) + "  " + StringFormat.famille("+", Famille.VIOLET) + "  "
				+ StringFormat.famille("+", Famille.VIOLET) + "  " + StringFormat.famille("+", Famille.VIOLET) + "  "
				+ StringFormat.famille("+", Famille.VIOLET) + "  " + StringFormat.famille("+", Famille.VIOLET) + "  "
				+ StringFormat.famille("+", Famille.VIOLET) + "  -  -");
		System.out.println(StringFormat.famille(Famille.ROUGE) + "  -  -  -  -  -  "
				+ StringFormat.famille("+", Famille.ROUGE) + "  " + StringFormat.famille("+", Famille.ROUGE) + "  "
				+ StringFormat.famille("+", Famille.ROUGE) + "  " + StringFormat.famille("+", Famille.ROUGE) + "  "
				+ StringFormat.famille("+", Famille.ROUGE) + "  " + StringFormat.famille("+", Famille.ROUGE) + "  "
				+ StringFormat.famille("+", Famille.ROUGE) + "  -");
		System.out.println(StringFormat.famille(Famille.BLEU) + "   -  -  -  -  -  -  "
				+ StringFormat.famille("+", Famille.BLEU) + "  " + StringFormat.famille("+", Famille.BLEU) + "  "
				+ StringFormat.famille("+", Famille.BLEU) + "  " + StringFormat.famille("+", Famille.BLEU) + "  "
				+ StringFormat.famille("+", Famille.BLEU) + "  " + StringFormat.famille("+", Famille.BLEU) + "  "
				+ StringFormat.famille("+", Famille.BLEU));
		System.out.print(">> ");
	}

	/*
	 * ! \brief Un choix invalide est indiqué au joueur et l'invite à rentrer un
	 * nouveau choix.
	 */
	@Override
	public void choixInvalide() {
		System.out.println("Choix invalide.");
		System.out.print(">> ");
	}

	/*
	 * ! \brief Annonce dans la console les gagnants de la partie.
	 * 
	 * \param gagnants Equipe gagnante
	 */
	@Override
	public void partieRemportee(Equipe gagnants) {
		System.out.println(StringFormat.emph("Les gagnants sont ... " + gagnants.getSlot1().getName() + " et "
				+ gagnants.getSlot2().getName() + " !"));
	}

	/*
	 * ! \brief Affiche la seed de génération aléatoire dans la console.
	 */
	@Override
	public void seed(Aleatoire random) {
		System.out.println(StringFormat.std("Seed : " + random.getSeed()));
	}

	private void afficherPliEnCours(VueJoueur vue) {
		System.out.println("\n--- Pli - (Atout " + vue.valeurAtout() + " " + StringFormat.famille(vue.couleurAtout())
				+ ") ------------------------------------------------------");
		for (CartePosee carte : vue.pliCourant()) {
			String joueur = vue.noms().get(carte.idJoueur());
			int equipe = (carte.idJoueur() == (vue.idJoueur() + 2) % vue.noms().size()) ? 1 : 2;
			System.out.println("\t" + StringFormat.joueur(joueur, equipe) + StringFormat.std(" joue la carte ")
					+ carte.carte().num() + " " + StringFormat.famille(carte.carte().famille()));
		}
	}

	private void afficherCartesJouables(VueJoueur vue) {
		System.out.println(
				StringFormat.std("=== Cartes Jouables ============================================================"));
		for (int i = 0; i < vue.indicesJouables().size(); i++) {
			Carte carte = vue.main().get(vue.indicesJouables().get(i));
			System.out.print("\t" + StringFormat.std(vue.indicesJouables().get(i) + ": ") + carte.num() + " "
					+ StringFormat.famille(carte.famille()));
		}
		System.out.println("");
	}

	/*
	 * ! \brief Affiche la main du joueur, avec les indices associés.
	 */
	private void afficherMain(VueJoueur vue) {
		System.out.println(
				StringFormat.std("\n--- Main -----------------------------------------------------------------------"));
		for (int i = 0; i < vue.main().size(); i++) {
			Carte carte = vue.main().get(i);
			System.out.print(
					"\t" + StringFormat.std(i + ": ") + carte.num() + " " + StringFormat.famille(carte.famille()));
		}
		System.out.println("");
	}

	/*
	 * ! \brief Attend l'intervention d'un joueur en particuler pour continuer.
	 */
	private void attenteJoueur(String joueur, Strategie typeJoueur) {
		if (typeJoueur.getClass() == JoueurHumainConsole.class) {
			clearConsole();
			System.out.println("En attente de " + joueur + StringFormat.std(" (Appuyer sur ENTRÉE pour continuer)"));
			scanner.nextLine();
		}
	}

	/*
	 * ! \brief attend l'intervention d'un joueur pour continuer, si le joueur est
	 * humain.
	 */
	private void attente(Strategie typeJoueur) {
		if (typeJoueur.getClass() == JoueurHumainConsole.class) {
			System.out.println(StringFormat.std("\nAppuyez sur ENTRÉE pour continuer"));
			scanner.nextLine();
		}
	}

	/*
	 * ! \brief attend l'intervention d'un joueur pour continuer.
	 */
	private void attente() {
		System.out.println(StringFormat.std("\nAppuyez sur ENTRÉE pour continuer"));
		scanner.nextLine();
	}

	/*
	 * ! \brief Vide la console.
	 */
	private void clearConsole() {
		for (int i = 0; i < 50; i++)
			System.out.println("");
	}
}
