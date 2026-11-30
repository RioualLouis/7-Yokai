package ui;

import java.util.ArrayList;
import java.util.List;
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
	/*! Nombre de cartes affichées par ligne pour la main. */
	private static final int CARTES_PAR_LIGNE = 4;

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

		System.out.println(StringFormat.titre("Pli terminé",
				StringFormat.atout(vueFinale.valeurAtout(), vueFinale.couleurAtout())));
		for (CartePosee carte : vueFinale.pliCourant()) {
			String joueur = vueFinale.noms().get(carte.idJoueur());
			afficherCartePosee(joueur, 0, carte.carte());
		}

		System.out.println("\n  " + StringFormat.emph(vueFinale.noms().get(idVainqueur) + " remporte le pli !"));

		attente();
	}

	/*
	 * ! \brief Affiche la fin de la manche dans la console.
	 */
	@Override
	public void mancheRemportee(Equipe gagnants) {
		System.out.println("\n" + StringFormat.titre("Manche terminée"));

		System.out.println("\n  " + StringFormat.joueur(gagnants.getSlot1().getName(), 0) + StringFormat.std(" et ")
				+ StringFormat.joueur(gagnants.getSlot2().getName(), 0) + " remportent la manche !");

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

		afficherTourDe(vue);
		System.out.println(
				StringFormat.titre("Phase d'échange", StringFormat.atout(vue.valeurAtout(), vue.couleurAtout())));

		afficherMain(vue);

		System.out.println();
		System.out.println(StringFormat.commande("_ _ _", "Indices des trois cartes à échanger"));
		System.out.println(StringFormat.commande("r    ", "Répartition des cartes par couleur"));

		System.out.print(StringFormat.invite());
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

		afficherTourDe(vue);
		System.out.println(StringFormat.titre("Résultat de l'échange"));
		afficherMain(vue);

		System.out.println("\n" + StringFormat.sousTitre("Cartes récupérées"));
		System.out.print("  ");
		for (Carte carte : nouvellesCartes) {
			System.out.print("   " + StringFormat.carte(carte));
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

		System.out.println();
		afficherTourDe(vue);
		System.out.println(StringFormat.titre("Tour de jeu",
				score("Manches", manchesEquipe, manchesAdverses) + "  " + score("Plis", plisEquipe, plisAdverses)
						+ "  " + score("Boss", bossEquipe, bossAdverses)));

		afficherMain(vue);
		afficherCartesJouables(vue);

		System.out.println();
		System.out.println(StringFormat.commande("_", "Indice de la carte à jouer"));
		System.out.println(StringFormat.commande("r", "Répartition des cartes par couleur"));

		System.out.print(StringFormat.invite());
	}

	/*
	 * ! \brief Permet à l'observateur de réaliser une action lorsque la grille de
	 * répartition des cartes est demandée. Les cartes de valeur 7 (colonne 7)
	 * sont mises en évidence.
	 */
	public void grilleCartesDemandee() {
		StringBuilder entete = new StringBuilder("\n        ");
		for (int num = 1; num <= 13; num++) {
			String colonne = String.format("%3d", num);
			entete.append(num == 7 ? StringFormat.strike(colonne) : StringFormat.std(colonne));
		}
		System.out.println(entete);

		for (Famille famille : Famille.values()) {
			StringBuilder ligne = new StringBuilder("  " + StringFormat.famille(String.format("%-6s", famille), famille));
			for (int num = 1; num <= 13; num++) {
				boolean presente = num >= famille.getDebut() && num <= famille.getFin();
				String symbole = presente ? (num == 7 ? "★" : "■") : "·";
				ligne.append("  ").append(presente ? StringFormat.famille(symbole, famille) : StringFormat.std(symbole));
			}
			System.out.println(ligne);
		}
		System.out.print(StringFormat.invite());
	}

	/*
	 * ! \brief Un choix invalide est indiqué au joueur et l'invite à rentrer un
	 * nouveau choix.
	 */
	@Override
	public void choixInvalide() {
		System.out.println(StringFormat.erreur("Choix invalide."));
		System.out.print(StringFormat.invite());
	}

	/*
	 * ! \brief Annonce dans la console les gagnants de la partie.
	 *
	 * \param gagnants Equipe gagnante
	 */
	@Override
	public void partieRemportee(Equipe gagnants) {
		System.out.println("\n" + StringFormat.titre("Fin de partie"));
		System.out.println("\n  " + StringFormat.emph("Les gagnants sont ... " + gagnants.getSlot1().getName() + " et "
				+ gagnants.getSlot2().getName() + " !") + "\n");
	}

	/*
	 * ! \brief Affiche la seed de génération aléatoire dans la console.
	 */
	@Override
	public void seed(Aleatoire random) {
		System.out.println(StringFormat.std("Seed : " + random.getSeed()));
	}

	private void afficherPliEnCours(VueJoueur vue) {
		System.out.println(StringFormat.titre("Pli en cours", StringFormat.atout(vue.valeurAtout(), vue.couleurAtout())));
		if (vue.pliCourant().isEmpty()) {
			System.out.println(StringFormat.sousTitre("Aucune carte posée"));
		}
		for (CartePosee carte : vue.pliCourant()) {
			String joueur = vue.noms().get(carte.idJoueur());
			int equipe = (carte.idJoueur() == (vue.idJoueur() + 2) % vue.noms().size()) ? 1 : 2;
			afficherCartePosee(joueur, equipe, carte.carte());
		}
	}

	private void afficherCartesJouables(VueJoueur vue) {
		System.out.println("\n" + StringFormat.sousTitre("Cartes jouables"));
		afficherCartes(vue.main(), vue.indicesJouables());
	}

	/*
	 * ! \brief Affiche la main du joueur, avec les indices associés.
	 */
	private void afficherMain(VueJoueur vue) {
		System.out.println("\n" + StringFormat.sousTitre("Main"));
		List<Integer> tous = new ArrayList<>();
		for (int i = 0; i < vue.main().size(); i++)
			tous.add(i);
		afficherCartes(vue.main(), tous);
	}

	/*
	 * ! \brief Affiche les cartes de la main correspondant aux indices donnés,
	 * alignées en colonnes.
	 */
	private void afficherCartes(List<Carte> main, List<Integer> indices) {
		for (int i = 0; i < indices.size(); i++) {
			int indice = indices.get(i);
			System.out.print("  " + StringFormat.carteIndexee(indice, main.get(indice)));
			if ((i + 1) % CARTES_PAR_LIGNE == 0 || i == indices.size() - 1)
				System.out.println();
		}
	}

	/*
	 * ! \brief Affiche une ligne "joueur ··· carte" pour une carte posée.
	 */
	private void afficherCartePosee(String joueur, int equipe, Carte carte) {
		System.out.println("    " + StringFormat.joueur(String.format("%-12s", joueur), equipe) + StringFormat.std("joue  ")
				+ StringFormat.carte(carte));
	}

	/*
	 * ! \brief Affiche le nom du joueur dont c'est le tour.
	 */
	private void afficherTourDe(VueJoueur vue) {
		System.out.println(StringFormat.std("Tour de ") + StringFormat.joueur(vue.noms().get(vue.idJoueur()), 0));
	}

	/*
	 * ! \brief Formate un score "Libellé équipe-adverses".
	 */
	private String score(String libelle, int equipe, int adverses) {
		return StringFormat.std(libelle + " ") + StringFormat.joueur("" + equipe, 1) + StringFormat.std("-")
				+ StringFormat.joueur("" + adverses, 2);
	}

	/*
	 * ! \brief Attend l'intervention d'un joueur en particuler pour continuer.
	 */
	private void attenteJoueur(String joueur, Strategie typeJoueur) {
		if (typeJoueur.getClass() == JoueurHumainConsole.class) {
			clearConsole();
			System.out.println("En attente de " + StringFormat.joueur(joueur, 0)
					+ StringFormat.std("  (ENTRÉE pour continuer)"));
			scanner.nextLine();
		}
	}

	/*
	 * ! \brief attend l'intervention d'un joueur pour continuer, si le joueur est
	 * humain.
	 */
	private void attente(Strategie typeJoueur) {
		if (typeJoueur.getClass() == JoueurHumainConsole.class) {
			attente();
		}
	}

	/*
	 * ! \brief attend l'intervention d'un joueur pour continuer.
	 */
	private void attente() {
		System.out.println("\n" + StringFormat.std("ENTRÉE pour continuer"));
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
