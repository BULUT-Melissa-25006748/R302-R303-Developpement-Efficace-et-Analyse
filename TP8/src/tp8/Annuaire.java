package tp8;

import java.util.HashMap;
import java.util.Map;

public class Annuaire {
	private Map<String, Long> contacts;

	public Annuaire() {
		this.contacts = new HashMap<>();
	}

	public void ajouter(String nom, long numero) {
		if (nom == null || nom.isBlank()) {
			throw new IllegalArgumentException("Le nom ne peut pas être vide");
		}
		contacts.put(nom, numero);
	}

	public Long rechercher(String nom) {
		return contacts.get(nom);
	}

	public boolean modifier(String nom, long nouveauNumero) {
		if (!contacts.containsKey(nom)) {
			return false;
		}
		contacts.put(nom, nouveauNumero);
		return true;
	}

	public Long supprimer(String nom) {
		return contacts.remove(nom);
	}

	public boolean contient(String nom) {
		return contacts.containsKey(nom);
	}

	public int taille() {
		return contacts.size();
	}

	private String formaterNumero(long numero) {
		return String.format("%010d", numero);
	}

	public void afficher() {
		System.out.println("=== Annuaire téléphonique (" + contacts.size() + " contacts) ===");
		for (Map.Entry<String, Long> entree : contacts.entrySet()) {
			System.out.println(" - " + entree.getKey() + " : " + formaterNumero(entree.getValue()));
		}
	}
}
