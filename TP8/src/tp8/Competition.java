package tp8;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class Competition {
	private String nom;
	private Set<Amateur> amateurs;
	private Set<Competiteur> competiteurs;

	public Competition(String nom) {
		this.nom = nom;
		this.amateurs = new HashSet<>();
		this.competiteurs = new TreeSet<>();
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

	public boolean ajouterCompetiteur(Competiteur competiteur) {
		return competiteurs.add(competiteur);
	}

	public boolean retirerCompetiteur(Competiteur competiteur) {
		return competiteurs.remove(competiteur);
	}

	public Set<Competiteur> getCompetiteurs() {
		return competiteurs;
	}

	public void afficherCompetiteurs() {
		System.out.println("=== Compétiteurs de " + nom + " (classés par score) ===");
		int rang = 1;
		for (Competiteur c : competiteurs) {
			System.out.println(" " + rang + ". " + c);
			rang++;
		}
	}
}
