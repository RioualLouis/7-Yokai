package bot;

import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import engine.VueJoueur;
import engine.VueJoueur.Phase;
import model.Strategie;
import ui.ObservateurPartie;

public class JoueurHumainConsole implements Strategie {
	private Scanner scanner;

	private List<ObservateurPartie> observateurs;

	public JoueurHumainConsole(Scanner s, List<ObservateurPartie> obs) {
		scanner = s;
		this.observateurs = obs;
	}

	public int[] choisirCartesEchange(VueJoueur vue) {
		int[] selectionJoueur = repl(vue);
		return selectionJoueur;
	}

	public int choisirCarte(VueJoueur vue) {
		int selectionJoueur = repl(vue)[0];
		return selectionJoueur;
	}

	/*
	 * ! \brief Gère les entrées du joueur dans l'entrée standard pour renvoyer les
	 * cartes à échanger lors de la phase d'échange.
	 * 
	 * \param vue Vue joueur servant à l'affichage pour le joueur.
	 */
	private int[] repl(VueJoueur vue) {

		while (true) {
			String reponse = scanner.nextLine();

			boolean valide = reponseValide(reponse, vue.phase(), vue.indicesJouables());

			// Cas non valide
			if (!valide) {

				// Envoyer aux observateurs
				observateurs.forEach(o -> o.choixInvalide());

				scanner.reset();
				continue;
			}

			// Cas valide
			String[] arguments = reponse.split(" ");

			switch (vue.phase()) {
			case ECHANGE -> {
				switch (arguments[0]) {
				case "repartition", "r" -> {
					observateurs.forEach(o -> o.grilleCartesDemandee());

					scanner.reset();
					continue;
				}
				default -> {
					return new int[] { Integer.parseInt(arguments[0]), Integer.parseInt(arguments[1]),
							Integer.parseInt(arguments[2]) };
				}
				}
			}

			case JEU -> {
				switch (arguments[0]) {
				case "repartition", "r" -> {
					observateurs.forEach(o -> o.grilleCartesDemandee());

					scanner.reset();
					continue;
				}
				default -> {
					return new int[] { Integer.parseInt(arguments[0]) };
				}
				}
			}
			}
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
		Pattern pattern = Pattern.compile("");

		String repartition = "r|repartition";

		switch (phase) {
		case ECHANGE -> {
			String choix = "[0-9]{1,2} [0-9]{1,2} [0-9]{1,2}";

			pattern = Pattern.compile(choix + "|" + repartition);
		}
		case JEU -> {
			String choix = "";
			for (int i = 0; i < indicesJouables.size(); i++) {
				choix += (i < indicesJouables.size() - 1) ? indicesJouables.get(i) + "|" : indicesJouables.get(i);
			}

			pattern = Pattern.compile(choix + "|" + repartition);
		}
		}

		Matcher matcher = pattern.matcher(input);

		return matcher.find();
	}
}
