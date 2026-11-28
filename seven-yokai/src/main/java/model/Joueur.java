/*!
 * \file Joueur.java
 * 
 * Classe pour définir un joueur. Chque joueur possède une stratégie propre et fait 
 * partie d'une équipe.
 */

package model;

import java.util.ArrayList;
import java.util.List;

public class Joueur {
	private static final int TAILLE_MAIN = 12;
	public static final String[] TROMBINOSCOPE = { "Jerry", "Aristourte", "Luminoux", "Pti'Louis", "Galapagos",
			"Guimauve", };

	private int id;
	private String name;
	private final Strategie type;
	private Equipe equipe;
	private List<Carte> main;

	/*
	 * ! \brief Constructeur d'un joueur.
	 * 
	 * \param jType Stratégie du joueur. \param jEquipe Equipe à laquelle appartient
	 * le joueur
	 * 
	 * La main d'un joueur ne peut contenir que 12 cartes au maximum.
	 */
	public Joueur(int id, Strategie jType, Equipe jEquipe, String inputName) {
		this.id = id;
		this.name = inputName;
		type = jType;
		equipe = jEquipe;
		main = new ArrayList<>();
	}

	/*
	 * ! \brief Accesseur de l'identifiant du joueur.
	 */
	public int getId() {
		return this.id;
	}

	/*
	 * ! \brief Accesseur du nom du joueur.
	 */
	public String getName() {
		return this.name;
	}

	/*
	 * ! \brief Accesseur de l'équipe du joueur.
	 */
	public Equipe getEquipe() {
		return equipe;
	}

	/*
	 * ! \brief Accesseur d'une carte à partir de son indice dans la main du joueur.
	 * 
	 * \param indice Indice de la carte voulue dans la main du joueur.
	 */
	public Carte getCarte(int indice) {
		return main.get(indice);
	}

	/*
	 * ! \brief Accesseur d'une carte à partir de son indice dans la main du joueur.
	 * 
	 * \param indice Indice de la carte voulue dans la main du joueur. \param carte
	 * Carte à placer à l'indice donné.
	 * 
	 * \return L'ancienne carte.
	 */
	public Carte remplacerCarte(int indice, Carte carte) {
		return this.main.set(indice, carte);
	}

	/*
	 * ! \brief Accesseur de la main du joueur
	 */
	public List<Carte> getMain() {
		return main;
	}

	/*
	 * ! \brief Accesseur de la stratégie du joueur.
	 */
	public Strategie getStrategie() {
		return type;
	}

	/*
	 * ! \brief Constitue la main du joueur à partir d'une séléction de 12 cartes
	 * piochées.
	 * 
	 * \param mainPiochee Selection de 12 cartes obtenue via la pioche.
	 * 
	 * Les cartes sont triées en fonction de leur couleur (Vert < Bleu), puis de
	 * leur valeur.
	 */
	public void constituerMain(Carte[] mainPiochee) throws Exception {
		if (mainPiochee.length != TAILLE_MAIN)
			throw new IllegalArgumentException("Nombre de cartes incorrect.");

		for (int i = 0; i < TAILLE_MAIN; i++) {
			main.add(mainPiochee[i]);
		}

		this.triMain();
	}

	public void reinitialiserMain() {
		while (main.size() > 0)
			main.removeFirst();
	}

	public void triMain() {
		for (int i = 1; i < this.main.size(); i++) {
			Carte key = this.main.get(i);
			int j = i - 1;

			while (j >= 0 && (this.main.get(j).famille().getFin() > key.famille().getFin()
					|| (this.main.get(j).famille().getFin() == key.famille().getFin()
							&& this.main.get(j).num() > key.num()))) {
				this.main.set(j + 1, this.main.get(j));
				j--;
			}
			this.main.set(j + 1, key);
		}
	}

	/*
	 * ! \brief Modifie une carte à un indice donné dans la main du joueur.
	 * 
	 * \param indice Indice de la carte à remplacer par la selection. \param
	 * selection Nouvelle carte à insérer dans la main du joueur.
	 */
	public void remplacerCartes(int i, Carte selection) throws Exception {
		if (i >= main.size())
			throw new ArrayIndexOutOfBoundsException("Indice hors limites");

		if (main.get(i).num() == 0)
			throw new NullPointerException("Aucune carte à cet emplacement dans la main.");

		main.remove(i);
		main.add(i, selection);
	}

	public void retirerCarte(int i) {
		main.remove(i);
	}
}
