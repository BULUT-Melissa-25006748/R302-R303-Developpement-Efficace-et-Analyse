public class TopScores {
	private static final int MAX_SCORES = 10;
	private MyLinkedList<Score> scores;

	public static class Score {
		private String joueur;
		private int points;

		public Score(String joueur, int points) {
			this.joueur = joueur;
			this.points = points;
		}

		public String getJoueur() {
			return joueur;
		}

		public int getPoints() {
			return points;
		}

		@Override
		public String toString() {
			return joueur + " : " + points + " pts";
		}
	}

	public TopScores() {
		this.scores = new MyLinkedList<>();
	}

	// Insère le score dans l'ordre décroissant et ne conserve que les 10 meilleurs
	public void ajouterScore(String joueur, int points) {
		Score nouveau = new Score(joueur, points);
		int pos = 0;
		while (pos < scores.size() && scores.get(pos).getPoints() >= points) {
			pos++;
		}
		if (pos < MAX_SCORES) {
			scores.add(pos, nouveau);
			if (scores.size() > MAX_SCORES) {
				scores.removeLast();
			}
		}
	}

	public void afficher() {
		System.out.println("=== Top " + MAX_SCORES + " des meilleurs scores ===");
		int rang = 1;
		for (Score s : scores) {
			System.out.println(rang + ". " + s);
			rang++;
		}
	}

	public static void main(String[] args) {
		TopScores classement = new TopScores();

		classement.ajouterScore("Alice", 1250);
		classement.ajouterScore("Bob", 980);
		classement.ajouterScore("Clara", 1840);
		classement.ajouterScore("David", 760);
		classement.ajouterScore("Emma", 2100);
		classement.ajouterScore("Farid", 1500);
		classement.ajouterScore("Gabriel", 890);
		classement.ajouterScore("Hana", 1720);
		classement.ajouterScore("Ines", 1310);
		classement.ajouterScore("Jules", 1100);

		// Scores supplémentaires : certains entrent dans le top 10, d'autres non
		classement.ajouterScore("Karim", 600);
		classement.ajouterScore("Lina", 1950);
		classement.ajouterScore("Mehdi", 2400);
		classement.ajouterScore("Nora", 1420);

		classement.afficher();
	}
}
