package tp8;

public class TestCompetition {

	public static void main(String[] args) {
		Competition comp = new Competition("Tournoi d'Aix");

		comp.ajouterAmateur(new Amateur("Lucas", 90));
		comp.ajouterAmateur(new Amateur("Sophie", 15));
		comp.ajouterAmateur(new Amateur("Yanis", 70));
		comp.ajouterAmateur(new Amateur("Camille", 40));

		comp.afficherAmateurs();
	}
}
