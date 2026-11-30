package ui;

import engine.Aleatoire;
import engine.VueJoueur;
import model.Carte;
import model.Equipe;
import model.Joueur;

public interface ObservateurPartie {
	/*
	 * ! \brief Permet à un observateur de réaliser une action en cas de carte
	 * posée.
	 * 
	 * \param joueur Joueur ayant posé la carte. \param carte Carte jouée par le
	 * joueur.
	 */
	default void cartePosee(Joueur joueur, Carte carte) {
	}

	/*
	 * ! \brief Permet à un observateur de réaliser une action en cas de pli
	 * remporté.
	 * 
	 * \param vue Vue du joueur ayant remporté le pli.
	 */
	default void pliRemporte(VueJoueur vueFinale, int idVainqueur) {
	}

	/*
	 * ! \brief Permet à un observateur de réaliser une action en cas de manche
	 * remportée.
	 * 
	 * \param gagnants Equipe gagnante de la manche.
	 */
	default void mancheRemportee(Equipe gagnants) {
	}

	/*
	 * ! \brief Permet à l'observateur de réaliser une action lorsque l'atout est
	 * révélé.
	 * 
	 * \param atout Famille atout pour cette manche.
	 */
	default void atoutRevele(Carte atout) {
	}

	/*
	 * ! \brief Permet à l'observateur de réaliser une action lorsque qu'un échange
	 * de carte est demandé.
	 * 
	 * vue Vue du joueur invité à échanger
	 */
	default void echangeDebute(VueJoueur vue) {
	}

	/*
	 * ! \brief Permet à l'observateur de réaliser une action lorsqu'un échange a
	 * été effectué.
	 * 
	 * 
	 * \param vue Vue du joueur ayant récupéré des cartes. \param
	 * indicesNouvellesCartes Indices de ses nouvelles cartes.
	 */
	default void echangeTermine(VueJoueur vue, Carte[] nouvellesCartes) {
	}

	/*
	 * ! \brief Permet à l'observateur de réaliser une action lorsque le tour d'un
	 * joueur débute.
	 * 
	 * \param vue Vue du joueur invité à jouer.
	 */
	default void tourDebute(VueJoueur vue) {
	}

	/*
	 * ! \brief Permet à l'observateur de réaliser une action lorsque la grille de
	 * répartition des cartes est demandée.
	 */
	default void grilleCartesDemandee() {
	}

	/*
	 * ! \brief Permet à l'observateur de réaliser une action lorsque le choix d'un
	 * joueur n'est pas valide.
	 */
	default void choixInvalide() {
	}

	/*
	 * ! \brief Permet à l'observateur de réaliser une action lorsque la partie est
	 * remportée
	 */
	default void partieRemportee(Equipe gagnants) {
	}

	/*
	 * ! \brief Réalise une action quand la seed de génération aléatoire est
	 * demandée.
	 */
	default void seed(Aleatoire random) {
	}
}
