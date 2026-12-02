package engine;

import java.util.List;
import java.util.Scanner;

import bot.BotAleatoire;
import bot.JoueurHumainConsole;
import model.Strategie;
import ui.ObservateurPartie;

public class FabriqueStrategie {
	private Aleatoire rng;
	private Scanner scanner;
	private List<ObservateurPartie> observateurs;

	public FabriqueStrategie(Aleatoire random, Scanner scanner, List<ObservateurPartie> observeurs) {
		this.rng = random;
		this.scanner = scanner;
		this.observateurs = observeurs;
	}

	public Strategie creer(TypeJoueur type) {
		switch (type) {
		case HUMAIN: {
			return new JoueurHumainConsole(this.scanner, this.observateurs);
		}
		case BOT_ALEATOIRE: {
			return new BotAleatoire(this.rng);
		}
		}
		return null;
	}

	public enum TypeJoueur {
		HUMAIN, BOT_ALEATOIRE
	}
}
