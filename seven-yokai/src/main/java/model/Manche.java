/*!
 * \file Manche.java
 * 
 * Contient tout ce qui se passe pendant une manche et le nécessaire pour sa préparation.
 */

package model;

import java.util.ArrayList;
import java.util.List;

import engine.Aleatoire;
import engine.VueJoueur;
import engine.VueJoueur.Phase;
import engine.VueJoueur.PliTermine;
import ui.ObservateurPartie;

public class Manche {
	private final Carte atout;
	private List<Joueur> joueurs;
	private List<Equipe> equipes;
	private int premierJoueur;
	private List<Carte> pioche;
	private List<PliTermine> historique = new ArrayList<PliTermine>();

	private List<ObservateurPartie> observateurs;

	/*
	 * ! \brief Constructeur d'une manche. Gère la préparation d'une manche, mélange
	 * les cartes et assigne les cartes aux joueurs.
	 * 
	 * \param atoutManche Couleur considérée comme l'atout pour cette manche. \param
	 * participants Liste des joueurs de la partie.
	 * 
	 * Le mélange des cartes utilise la graine de génération aléatoire de la partie
	 * pour la reproductivité des parties.
	 */
	public Manche(List<Joueur> participants, List<Equipe> equipes, Joueur dernierVainqueur, Aleatoire rng,
			List<ObservateurPartie> obs) throws Exception {
		joueurs = participants;
		this.equipes = equipes;

		this.observateurs = obs;

		// Pour déterminer le premier joueur en cas de non pioche de l'atout.
		Joueur premierJoueurReserve = null;

		pioche = buildPioche(rng);

		Carte[] mainPiochee = new Carte[12];
		for (Joueur joueur : participants) {
			for (int i = 0; i < mainPiochee.length; i++) {
				mainPiochee[i] = pioche.removeLast();

				// Attribution du premier joueur si aucun gagnant précédent n'a été donné
				// (première manche).
				if (dernierVainqueur == null && (mainPiochee[i].num() == 1 && mainPiochee[i].famille() == Famille.VERT))
					dernierVainqueur = joueur;
				if (mainPiochee[i].num() == 13 && mainPiochee[i].famille() == Famille.BLEU)
					premierJoueurReserve = joueur;
			}
			joueur.constituerMain(mainPiochee);
		}

		premierJoueur = (dernierVainqueur == null) ? joueurs.lastIndexOf(premierJoueurReserve)
				: joueurs.lastIndexOf(dernierVainqueur);

		// Détermination de l'atout
		// Verification qu'une seule carte reste dans la pioche
		if (pioche.size() != 1)
			throw new Exception("Distribution non-conforme : une seule carte doit rester dans la pioche ("
					+ pioche.size() + " restantes).");

		atout = pioche.get(0);

		// OBSERVATEURS
		observateurs.forEach(o -> o.atoutRevele(atout));

		// Échange de cartes entre les joueurs.
		for (Equipe equipe : this.equipes) {
			echangerCartes(equipe.getSlot1(), equipe.getSlot2());
		}
	}

	/*
	 * ! \brief Construit un pioche utilisable.
	 * 
	 * \param rng L'aléatoire utilisé ppour la partie.
	 * 
	 * \return Une liste contenant toutes les cartes.
	 */
	private static List<Carte> buildPioche(Aleatoire rng) {
		List<Carte> pioche = new ArrayList<>();

		for (Famille f : Famille.values()) {
			for (int numero = f.getDebut(); numero <= f.getFin(); numero++) {
				pioche.add(new Carte(numero, f));
			}
		}

		melanger(pioche, rng);

		return pioche;
	}

	/*
	 * ! \brief Mélange les cartes de la pioche en utilisant la méthode de
	 * Fisher-Yates.
	 * 
	 * \param pioche La listede carte à mélanger. \param seed Graine de génération
	 * aléatoire de la partie.
	 */
	private static void melanger(List<Carte> pioche, Aleatoire rng) {
		Carte tmp;
		int j;
		for (int i = pioche.size() - 1; i > 0; i--) {
			j = rng.nextInt(i + 1);
			tmp = pioche.get(i);
			pioche.set(i, pioche.get(j));
			pioche.set(j, tmp);
		}
	}

	/*
	 * ! \brief Accesseur pour la carte atout de la manche en cours.
	 */
	public Carte getAtout() {
		return this.atout;
	}

	/*
	 * ! \brief Accesseur pour la liste des joueurs.
	 */
	public List<Joueur> getParticipants() {
		return List.copyOf(joueurs);
	}

	/*
	 * ! \brief Accesseur pour le premier jour de la manche.
	 */
	public int getPremierJoueur() {
		return this.premierJoueur;
	}

	/*
	 * ! \brief Accesseur pour les équipes participant à la manche.
	 */
	public List<Equipe> getEquipes() {
		List<Equipe> res = new ArrayList<Equipe>();
		res.addAll(equipes);
		return res;
	}

	/*
	 * ! \brief Accesseur de l'historique des plis.
	 */
	public List<PliTermine> getHistorique() {
		return this.historique;
	}

	/*
	 * ! \brief Échange les cartes de deux joueurs lors de la phase préliminaire de
	 * la manche.
	 * 
	 * \param j1 Premier joueur. \param j2 Deuxième joueur.
	 * 
	 * Le choix des cartes à échanger appartient à la stratégie propre au joueur.
	 */
	public void echangerCartes(Joueur j1, Joueur j2) throws Exception {
		VueJoueur vueJ1 = VueJoueur.construireVue(j1.getId(), Phase.ECHANGE, this, new Pli(this.observateurs),
				List.of());
		VueJoueur vueJ2 = VueJoueur.construireVue(j2.getId(), Phase.ECHANGE, this, new Pli(this.observateurs),
				List.of());
		Carte[] cartesEchangeesJ1 = new Carte[3];
		Carte[] cartesEchangeesJ2 = new Carte[3];

		// Envoi aux observateurs :
		this.observateurs.forEach(o -> o.echangeDebute(vueJ1));
		int[] indicesTeamMate1 = j1.getStrategie().choisirCartesEchange(vueJ1);

		// Envoi aux observateurs :
		this.observateurs.forEach(o -> o.echangeDebute(vueJ2));
		int[] indicesTeamMate2 = j2.getStrategie().choisirCartesEchange(vueJ2);

		Carte[] tmp = new Carte[3];
		for (int i = 0; i < indicesTeamMate1.length; i++) {
			tmp[i] = j1.getCarte(indicesTeamMate1[i]);
			cartesEchangeesJ1[i] = j1.getCarte(indicesTeamMate1[i]);
		}

		// Remplacer les cartes du joueur 1
		for (int i = 0; i < indicesTeamMate1.length; i++) {
			j1.remplacerCarte(indicesTeamMate1[i], j2.getCarte(indicesTeamMate2[i]));
			cartesEchangeesJ2[i] = j2.getCarte(indicesTeamMate2[i]);
		}
		j1.triMain();

		// Remplacer les cartes du joueur 2
		for (int i = 0; i < indicesTeamMate2.length; i++) {
			j2.remplacerCarte(indicesTeamMate2[i], tmp[i]);
		}
		j2.triMain();

		// Construction des vue de fin d'échange.
		VueJoueur vueFinJ1 = VueJoueur.construireVue(j1.getId(), Phase.ECHANGE, this, new Pli(this.observateurs),
				List.of());
		VueJoueur vueFinJ2 = VueJoueur.construireVue(j2.getId(), Phase.ECHANGE, this, new Pli(this.observateurs),
				List.of());

		// Envoi aux observateurs :
		this.observateurs.forEach(o -> o.echangeTermine(vueFinJ1, cartesEchangeesJ2));
		this.observateurs.forEach(o -> o.echangeTermine(vueFinJ2, cartesEchangeesJ1));
	}

	/*
	 * ! \brief Déroulé complet de la manche.
	 */
	public Joueur jouerManche() throws Exception {
		int nombrePlis = 0;
		int conditionFin = 0;
		Joueur vainqueurPli = null;
		Equipe equipeVainqueurPli = null;
		Equipe gagnants = null;

		// Les plis s'enchainent tant qu'une condition de fin de manche n'est pas
		// remplie.
		while (conditionFin == 0) {
			Pli pliCourant = new Pli(this.observateurs);

			vainqueurPli = pliCourant.jouerPli(this);
			equipeVainqueurPli = vainqueurPli.getEquipe();

			equipeVainqueurPli.attribuerPli(1);

			nombrePlis++;
			historique
					.add(new PliTermine(pliCourant.getPliEnCours(), vainqueurPli.getId(), pliCourant.getNombreBoss()));
			conditionFin = (nombrePlis < 12) ? finDeManche() : 3;

			premierJoueur = joueurs.indexOf(vainqueurPli);
		}

		if (equipeVainqueurPli == null)
			throw new Exception("Manche non conclue, absence de vainqueur.");

		// Attribution du point de manche en fonction de la condition de fin.
		switch (conditionFin) {
		case 1 -> {
			for (Equipe e : equipes) {
				if (e.getBossGagnes() >= 4)
					gagnants = e;
			}
		}
		case 2 -> {
			for (Equipe e : equipes) {
				if (e.getPlisGagnes() != 7)
					gagnants = e;
			}
		}
		case 3 -> {
			gagnants = equipeVainqueurPli;
		}
		}
		gagnants.incrementerManchesGagnees();
		final Equipe equipeGagnante = gagnants;

		// Envoyer aux observateurs
		observateurs.forEach(o -> o.mancheRemportee(equipeGagnante));

		return vainqueurPli;
	}

	private int finDeManche() {
		boolean cond1 = false;
		boolean cond2 = false;

		for (Equipe e : equipes) {
			cond1 = cond1 || e.getBossGagnes() >= 4;
			cond2 = cond2 || e.getPlisGagnes() == 7;
		}

		if (cond1)
			return 1;
		if (cond2)
			return 2;

		return 0;
	}
}
