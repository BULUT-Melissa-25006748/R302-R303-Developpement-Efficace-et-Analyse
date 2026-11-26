package tp8;

import java.util.Objects;

public class Participant {
	private String nom;
	private int score;

	public Participant(String nom, int score) {
		this.nom = nom;
		this.score = score;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Participant autre = (Participant) obj;
		return score == autre.score && Objects.equals(nom, autre.nom);
	}

	@Override
	public int hashCode() {
		return Objects.hash(nom, score);
	}

	@Override
	public String toString() {
		return nom + " (score : " + score + ")";
	}
}
