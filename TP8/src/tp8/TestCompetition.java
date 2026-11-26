package tp8;

public class TestCompetition {

	public static void main(String[] args) {
		Competition comp = new Competition("Tournoi d'Aix");

		comp.ajouterAmateur(new Amateur("Lucas", 90));
		comp.ajouterAmateur(new Amateur("Sophie", 15));
		comp.ajouterAmateur(new Amateur("Yanis", 70));
		comp.ajouterAmateur(new Amateur("Camille", 40));

		// Ajout de 4 compétiteurs dans le désordre (dont 2 ex aequo à 150)
		comp.ajouterCompetiteur(new Competiteur("Ines", 120));
		comp.ajouterCompetiteur(new Competiteur("Hugo", 185));
		comp.ajouterCompetiteur(new Competiteur("Nadia", 150));
		comp.ajouterCompetiteur(new Competiteur("Adam", 150));

		comp.afficherAmateurs();
		System.out.println();
		comp.afficherCompetiteurs();
	}
}
