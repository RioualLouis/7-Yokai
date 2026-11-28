package ui;

import model.Carte;
import model.Famille;

public class StringFormat {
	private static final String RESET = "\u001B[0m";
	private static final String CLEAR_SCREEN = "\u001B[2J\u001B[H";
	private static final String BOLD = "\u001B[1m";
	private static final String DIM = "\u001B[2m";
	private static final String IT = "\u001B[3m";

	// Interface : neutres froids + un accent aqua.
	private static final String STANDARD = rgb(138, 146, 166); // texte secondaire
	private static final String TRAIT = rgb(78, 86, 108); // traits, séparateurs
	private static final String HIGHLIGHT = rgb(46, 242, 208); // accent aqua
	private static final String MAJOR = rgb(255, 184, 48); // or : cartes 7
	private static final String ERREUR = rgb(255, 59, 92);

	// Équipes : ciel / corail, hors des teintes de famille dominantes.
	private static final String ALLIES = rgb(64, 196, 255);
	private static final String ADVERSAIRES = rgb(255, 122, 69);

	/*
	 * ! \brief Code ANSI truecolor pour la couleur de texte (r, g, b).
	 */
	private static String rgb(int r, int g, int b) {
		return "\u001B[38;2;" + r + ";" + g + ";" + b + "m";
	}

	/* ! Largeur visible des titres et séparateurs. */
	public static final int LARGEUR = 64;

	/* ! Marqueur des cartes de valeur 7 (cartes majeures). */
	private static final String MARQUE_SEPT = "★";

	/*
	 * ! \brief Applique le formatage pour un texte standard.
	 *
	 * \param input La chaine à formater.
	 */
	public static String std(String input) {
		return STANDARD + input + RESET;
	}

	/*
	 * ! \brief Applique le formatage de texte pour un texte à mettre en évidence.
	 *
	 * \param input La chaine à formater.
	 */
	public static String emph(String input) {
		return BOLD + HIGHLIGHT + input + RESET;
	}

	/*
	 * ! \brief Applique le formatage de texte pour un texte important.
	 *
	 * \param input La chaine à formater.
	 */
	public static String strike(String input) {
		return IT + MAJOR + input + RESET;
	}

	/*
	 * ! \brief Applique le formatage de texte pour un nom de joueur.
	 *
	 * \param input La chaine à formater. \param equipe 1 : alliés, 2 : adversaires,
	 * autre : neutre.
	 */
	public static String joueur(String input, int equipe) {
		String teamColor = switch (equipe) {
		case 1 -> ALLIES;
		case 2 -> ADVERSAIRES;
		default -> "";
		};
		return teamColor + BOLD + input + RESET;
	}

	/*
	 * ! \brief Code couleur ANSI associé à une famille.
	 */
	private static String couleur(Famille famille) {
		if (famille == null)
			return "";
		return switch (famille) {
		case VERT -> rgb(52, 220, 120);
		case GRIS -> rgb(150, 166, 190);
		case ROSE -> rgb(255, 92, 190);
		case JAUNE -> rgb(255, 222, 64);
		case VIOLET -> rgb(160, 104, 255);
		case ROUGE -> rgb(255, 64, 80);
		case BLEU -> rgb(64, 120, 255);
		};
	}

	/*
	 * ! \brief Variante claire de la couleur d'une famille, utilisée pour la valeur
	 * des cartes.
	 */
	private static String couleurValeur(Famille famille) {
		if (famille == null)
			return "";
		return switch (famille) {
		case VERT -> rgb(150, 255, 190);
		case GRIS -> rgb(214, 224, 240);
		case ROSE -> rgb(255, 170, 225);
		case JAUNE -> rgb(255, 242, 160);
		case VIOLET -> rgb(205, 175, 255);
		case ROUGE -> rgb(255, 150, 155);
		case BLEU -> rgb(150, 185, 255);
		};
	}

	/*
	 * ! \brief Permet d'afficher un texte avec la couleur d'une famille.
	 *
	 * \param input Texte à colorer. \param famille Famille dont on prend la
	 * couleur.
	 */
	public static String famille(String input, Famille famille) {
		return BOLD + couleur(famille) + input + RESET;
	}

	/*
	 * ! \brief Nom de la famille, coloré.
	 */
	public static String famille(Famille famille) {
		return famille("" + famille, famille);
	}

	/*
	 * ! \brief Formate une carte complète (valeur + famille), à largeur fixe pour
	 * permettre l'alignement. Les 7 sont soulignés et marqués d'une étoile.
	 *
	 * Exemples : " 3 VERT ", "★7 BLEU ", "12 ROUGE "
	 *
	 * \param carte Carte à formater.
	 */
	public static String carte(int num, Famille famille) {
		String nom = String.format("%-6s", famille);
		if (num == 7) {
			return BOLD + MAJOR + MARQUE_SEPT + couleurValeur(famille) + "7 " + couleur(famille) + nom.strip() + RESET
					+ " ".repeat(nom.length() - nom.strip().length());
		}
		return BOLD + couleurValeur(famille) + String.format("%2d ", num) + RESET + couleur(famille) + nom + RESET;
	}

	public static String carte(Carte carte) {
		return carte(carte.num(), carte.famille());
	}

	/*
	 * ! \brief Formate une carte précédée de son indice dans la main.
	 *
	 * Exemple : " 4 │ 11 VIOLET"
	 */
	public static String carteIndexee(int indice, Carte carte) {
		return std(String.format("%2d", indice)) + TRAIT + " │ " + RESET + carte(carte);
	}

	/*
	 * ! \brief Affichage de l'atout courant.
	 */
	public static String atout(int valeur, Famille famille) {
		String marque = (valeur == 7) ? MAJOR + MARQUE_SEPT : "";
		return std("Atout ") + BOLD + marque + couleurValeur(famille) + valeur + " " + couleur(famille) + famille
				+ RESET;
	}

	/*
	 * ! \brief Titre de section : "── Titre ───────────── info ──", à largeur fixe.
	 *
	 * \param titre Titre de la section. \param info Information complémentaire
	 * alignée à droite (peut être vide).
	 */
	public static String titre(String titre, String info) {
		String gauche = TRAIT + "── " + RESET + emph(titre) + " ";
		String droite = info.isEmpty() ? "" : " " + info + " ";
		int reste = LARGEUR - longueurVisible(gauche) - longueurVisible(droite) - 2;
		return gauche + TRAIT + "─".repeat(Math.max(reste, 2)) + RESET + droite + TRAIT + "──" + RESET;
	}

	public static String titre(String titre) {
		return titre(titre, "");
	}

	/*
	 * ! \brief Sous-titre discret, sans trait : utilisé pour les sous-parties d'une
	 * section (main, cartes jouables...).
	 */
	public static String sousTitre(String input) {
		return DIM + "  " + input + RESET;
	}

	/*
	 * ! \brief Ligne de séparation pleine largeur.
	 */
	public static String ligne() {
		return TRAIT + "─".repeat(LARGEUR) + RESET;
	}

	/*
	 * ! \brief Aide sur une commande : "  r  Répartition des cartes".
	 */
	public static String commande(String touche, String description) {
		return "  " + touche + "  " + std(description);
	}

	/*
	 * ! \brief Invite de saisie.
	 */
	public static String invite() {
		return ">> ";
	}

	/*
	 * ! \brief Message d'erreur discret.
	 */
	public static String erreur(String input) {
		return BOLD + ERREUR + "✗ " + RESET + std(input);
	}

	/*
	 * ! \brief Longueur visible d'une chaine (sans les séquences ANSI).
	 */
	public static int longueurVisible(String input) {
		return input.replaceAll("\u001B\\[[0-9;]*m", "").length();
	}

	/*
	 * ! \brief Renvoit de quoi effacer la console.
	 */
	public static String eraser() {
		return CLEAR_SCREEN;
	}
}
