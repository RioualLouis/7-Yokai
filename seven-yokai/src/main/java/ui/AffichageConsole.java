package ui;

import engine.VueJoueur;
import engine.VueJoueur.CartePosee;
import engine.VueJoueur.Phase;
import model.Carte;
import model.Joueur;

public class AffichageConsole implements ObservateurPartie {

	/*
	 * ! \brief Affiche qui a posé quelle carte dans la console.
	 * 
	 * \param joueur Joueur ayant joué la carte. \param carte Carte jouée par le
	 * joueur.
	 */
	@Override
	public void cartePosee(Joueur joueur, Carte carte) {
		System.out.println("\t" + StringFormat.joueur(joueur.getName(), 0) + StringFormat.std(" joue la carte ")
				+ carte.num() + " " + StringFormat.famille(carte.famille()));
	}

	/*
	 * ! \brief Affiche le joueur gagnant du pli dans la console.
	 * 
	 * \param joueur Joueur gagnant du pli.
	 */
	@Override
	public void pliRemporte(Joueur joueur) {
		System.out.println(StringFormat.joueur(joueur.getName(), 0) + StringFormat.std(" Remporte le pli !\n"));
	}

	/*
	 * ! \brief Affiche la fin de la manche dans la console.
	 */
	@Override
	public void mancheRemportee() {
		System.out.println(StringFormat.emph("== Manche terminée ! ==\n"));
	}

	/*
	 * ! \brief Annonce l'atout pour cette manche.
	 * 
	 * \param atout La famille atout pour cette manche.
	 */
	@Override
	public void atoutRevele(Carte atout) {
		System.out.println(StringFormat.std("La famille atout pour cette manche est : ") + atout.num() + " "
				+ StringFormat.famille(atout.famille()));
	}

	/*
	 * ! \brief Affiche une aide pour la phase en cours.
	 * 
	 * \param phase Phase en cours.
	 */
	public static void afficherAide(Phase phase, VueJoueur vue) {
		System.out.println("");

		switch (phase) {
		case ECHANGE -> {
			System.out.println(StringFormat.std("Tour de " + vue.noms().get(vue.idJoueur()))
					+ StringFormat.emph(" --- Phase d'échange - ") + "(Atout " + vue.valeurAtout() + " "
					+ StringFormat.famille(vue.couleurAtout()) + ")"
					+ StringFormat.emph(" ------------------------------------------"));
			System.out.println("  _ _ _  " + StringFormat.std("Indices des trois cartes à échanger.\t"));
		}
		case JEU -> {
			int manchesEquipe = vue.scoreEquipe().nbManches();
			int manchesAdverses = vue.scoreAdverse().nbManches();

			int plisEquipe = vue.scoreEquipe().nbPlis();
			int plisAdverses = vue.scoreAdverse().nbPlis();

			int bossEquipe = vue.scoreEquipe().nbBoss();
			int bossAdverses = vue.scoreAdverse().nbBoss();
			System.out.println(StringFormat.std("Tour de " + vue.noms().get(vue.idJoueur())) + StringFormat.emph(
					" --- Tour de jeu - (Manches : " + manchesEquipe + "|" + manchesAdverses + " ; Plis : " + plisEquipe
							+ "|" + plisAdverses + " ; Boss : " + bossEquipe + "|" + bossAdverses + ") --------"));
			System.out.println("  _  " + StringFormat.std("Indice de la carte à jouer.\t") + "  equipe  "
					+ StringFormat.std("Afficher les statistiques de l'équipe."));
		}
		}
	}

	public static void afficherPliEnCours(VueJoueur vue) {
		System.out.println("\n--- Pli - (Atout " + vue.valeurAtout() + " " + StringFormat.famille(vue.couleurAtout())
				+ ") ------------------------------------------------------");
		for (CartePosee carte : vue.pliCourant()) {
			String joueur = vue.noms().get(carte.idJoueur());
			int equipe = (carte.idJoueur() == (vue.idJoueur() + 2) % vue.noms().size()) ? 1 : 2;
			System.out.println("\t" + StringFormat.joueur(joueur, equipe) + StringFormat.std(" joue la carte ")
					+ carte.carte().num() + " " + StringFormat.famille(carte.carte().famille()));
		}
	}

	public static void afficherCartesJouables(VueJoueur vue) {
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
	public static void afficherMain(VueJoueur vue) {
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
	 * ! \brief Affiche un message en attente d'un joueur
	 */
	public static void affichageAttente(VueJoueur vue) {
		String joueur = vue.noms().get(vue.idJoueur());
		System.out.println("En attente de " + joueur + StringFormat.std(" (Appuyer sur ENTRÉE pour continuer)"));
	}

	/*
	 * ! \brief Vide la console.
	 */
	public static void clearConsole() {
		for (int i = 0; i < 50; i++)
			System.out.println("");
	}
}
