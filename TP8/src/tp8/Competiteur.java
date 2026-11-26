package tp8;

public class Competiteur extends Participant implements Comparable<Competiteur> {

	public Competiteur(String nom, int score) {
		super(nom, score);
	}

	// Classement par score décroissant ; en cas d'égalité de score, départage par nom
	// pour éviter que TreeSet considère deux compétiteurs ex aequo comme identiques
	@Override
	public int compareTo(Competiteur autre) {
		int cmpScore = Integer.compare(autre.getScore(), this.getScore());
		if (cmpScore != 0) {
			return cmpScore;
		}
		int cmpNom = this.getNom().compareToIgnoreCase(autre.getNom());
		if (cmpNom != 0) {
			return cmpNom;
		}
		return this.getNom().compareTo(autre.getNom());
	}

	@Override
	public String toString() {
		return "[Compétiteur] " + super.toString();
	}
}
