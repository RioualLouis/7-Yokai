package bot;

import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import engine.VueJoueur;
import engine.VueJoueur.Phase;
import model.Strategie;
import ui.AffichageConsole;

public class JoueurHumainConsole implements Strategie {
	private Scanner scanner;

	public JoueurHumainConsole(Scanner s) {
		scanner = s;
	}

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

		attendreJoueur(vue);

		while (true) {

			AffichageConsole.afficherAide(vue.phase(), vue);
			AffichageConsole.afficherMain(vue);
			System.out.print(">> ");
			String reponse = scanner.nextLine();

			boolean valide = reponseValide(reponse, vue.phase(), List.of());

			// Cas non valide
			if (!valide) {
				System.out.println("Choix invalide.");
				scanner.reset();
				continue;
			}

			// Cas valide
			String[] arguments = reponse.split(" ");

			// Cas d'une séléction
			if (arguments.length == 3) {
				AffichageConsole.clearConsole();
				System.out.println("");
				return new int[] { Integer.parseInt(arguments[0]), Integer.parseInt(arguments[1]),
						Integer.parseInt(arguments[2]) };
			}

			// Cas d'une demande de vue
			// switch (arguments[0]) {
			// default -> throw new IllegalArgumentException("Option inconnue : " +
			// arguments[0]);
			// }

			scanner.reset();
		}
	}

	/*
	 * ! \brief Gère les entrées du joueur dans l'entrée standard pour renvoyer la
	 * carte jouée par le joueur.
	 * 
	 * \param vue Vue joueur servant à l'affichage pour le joueur.
	 */
	private int replTour(VueJoueur vue) {

		attendreJoueur(vue);

		while (true) {
			AffichageConsole.afficherPliEnCours(vue);
			AffichageConsole.afficherAide(vue.phase(), vue);
			AffichageConsole.afficherMain(vue);
			AffichageConsole.afficherCartesJouables(vue);
			System.out.print(">> ");
			String reponse = scanner.nextLine();

			boolean valide = reponseValide(reponse, vue.phase(), vue.indicesJouables());

			// Cas non valide
			if (!valide) {
				System.out.println("Choix invalide.");
				scanner.reset();
				continue;
			}

			// Cas valide
			String[] arguments = reponse.split(" ");

			switch (arguments[0]) {
			case "equipe" -> {
				AffichageConsole.clearConsole();
			}
			default -> {
				AffichageConsole.clearConsole();
				return Integer.parseInt(arguments[0]);
			}
			}

			scanner.reset();
		}

	}

	/*
	 * ! \brief Valide la réponse entrée sur l'entrée standard par rapport à la
	 * phase.
	 * 
	 * \param input Réponse de l(entrée standard. \param phase Phase actuelle, utile
	 * à l'affichage d'aide.
	 * 
	 * \return Booléen si la réponse est valide ou non.
	 */
	private boolean reponseValide(String input, Phase phase, List<Integer> indicesJouables) {
		Pattern pattern = Pattern.compile(".");
		switch (phase) {
		case ECHANGE -> {
			String choix = "[0-9]{1,2} [0-9]{1,2} [0-9]{1,2}";
			String statsEquipe = "equipe";
			String statsJoueur = "stats";

			pattern = Pattern.compile(choix + "|" + statsEquipe + "|" + statsJoueur);
		}
		case JEU -> {
			String choix = "";
			for (int i = 0; i < indicesJouables.size(); i++) {
				choix += (i < indicesJouables.size() - 1) ? indicesJouables.get(i) + "|" : indicesJouables.get(i);
			}

			pattern = Pattern.compile(choix);
		}
		}

		Matcher matcher = pattern.matcher(input);

		return matcher.find();
	}

	private void attendreJoueur(VueJoueur vue) {
		AffichageConsole.affichageAttente(vue);
		scanner.nextLine();
		scanner.reset();
		AffichageConsole.clearConsole();
	}
}
