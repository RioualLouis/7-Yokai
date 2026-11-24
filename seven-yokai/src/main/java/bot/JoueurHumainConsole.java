package bot;

import java.util.Scanner;

import engine.VueJoueur;
import engine.VueJoueur.Phase;
import model.Strategie;
import ui.AffichageConsole;

public class JoueurHumainConsole implements Strategie {
	public int[] choisirCartesEchange(VueJoueur vue) {
		int[] selectionJoueur = replEchange(vue);
		return selectionJoueur;
	}

	public int choisirCarte(VueJoueur vue) {
		int selectionJoueur = replTour(vue);
		return selectionJoueur;
	}

	/*
	 * ! \brief Gère les entrées du joueur dans l'entrée standard pour renvoyer les
	 * cartes à échanger lors de la phase d'échange.
	 * 
	 * \param vue Vue joueur servant à l'affichage pour le joueur.
	 */
	private int[] replEchange(VueJoueur vue) {

	}

	/*
	 * ! \brief Gère les entrées du joueur dans l'entrée standard pour renvoyer la
	 * carte jouée par le joueur.
	 * 
	 * \param vue Vue joueur servant à l'affichage pour le joueur.
	 */
	private int replTour(VueJoueur vue) {

	}

	/*
	 * ! \brief Récupère une entrée sur l'entrée standard et affiche l'aide
	 * appropriée.
	 * 
	 * \param phase Phase actuelle, utile à l'affichage d'aide.
	 */
	private String stdInInput(Phase phase) {
		System.out.flush();
		AffichageConsole.afficheAide(phase);
		Scanner scanner = new Scanner(System.in);
		System.out.print(">> ");

		String input = scanner.next();
		return input;
	}
}
