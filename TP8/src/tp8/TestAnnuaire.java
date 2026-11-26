package tp8;

public class TestAnnuaire {

	public static void main(String[] args) {
		Annuaire annuaire = new Annuaire();

		annuaire.ajouter("Alice Martin", 612345678L);
		annuaire.ajouter("Bruno Durand", 698765432L);
		annuaire.ajouter("Chloe Petit", 755443322L);
		annuaire.ajouter("David Moreau", 442112233L);

		annuaire.afficher();

		System.out.println("\nRecherche de 'Chloe Petit' : " + annuaire.rechercher("Chloe Petit"));
		System.out.println("Recherche de 'Inconnu' : " + annuaire.rechercher("Inconnu"));

		boolean modifie = annuaire.modifier("Bruno Durand", 601020304L);
		System.out.println("\nModification de 'Bruno Durand' réussie ? " + modifie);
		System.out.println("Modification de 'Inconnu' réussie ? " + annuaire.modifier("Inconnu", 600000000L));

		Long supprime = annuaire.supprimer("David Moreau");
		System.out.println("Suppression de 'David Moreau' (ancien numéro : " + supprime + ")");

		System.out.println();
		annuaire.afficher();
	}
}
