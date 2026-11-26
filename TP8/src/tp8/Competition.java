package tp8;

import java.util.HashSet;
import java.util.Set;

public class Competition {
	private String nom;
	private Set<Amateur> amateurs;

	public Competition(String nom) {
		this.nom = nom;
		this.amateurs = new HashSet<>();
	}

	public String getNom() {
		return nom;
	}

	public boolean ajouterAmateur(Amateur amateur) {
		return amateurs.add(amateur);
	}

	public boolean retirerAmateur(Amateur amateur) {
		return amateurs.remove(amateur);
	}

	public Set<Amateur> getAmateurs() {
		return amateurs;
	}

	public void afficherAmateurs() {
		System.out.println("=== Amateurs de " + nom + " (non classés) ===");
		for (Amateur a : amateurs) {
			System.out.println(" - " + a);
		}
	}
}
