package tp6;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.Random;

public class Quicksort {
	private static final Random RANDOM = new Random();

	public static int partition(ArrayList<Integer> liste, int debut, int fin) {
		int pivot = liste.get(fin);
		int i = debut;

		for (int j = debut; j < fin; j++) {
			if (liste.get(j) <= pivot) {
				Collections.swap(liste, i, j);
				i++;
			}
		}
		Collections.swap(liste, fin, i);
		return i;
	}

	public static void quicksort(ArrayList<Integer> liste, int debut, int fin) {
		if (debut < fin) {
			int indexPivot = partition(liste, debut, fin);
			quicksort(liste, debut, indexPivot - 1);
			quicksort(liste, indexPivot + 1, fin);
		}
	}

	// Partie 2.2 : initialisation aléatoire d'une ArrayList de taille size
	public static void randomInit(ArrayList<Integer> input, int size) {
		input.clear();
		input.ensureCapacity(size);
		for (int i = 0; i < size; i++) {
			input.add(RANDOM.nextInt(size * 10));
		}
	}

	public static boolean estTrie(ArrayList<Integer> liste) {
		for (int i = 1; i < liste.size(); i++) {
			if (liste.get(i - 1) > liste.get(i)) {
				return false;
			}
		}
		return true;
	}

	public static double mesurerQuicksort(ArrayList<Integer> liste) {
		long debutTemps = System.nanoTime();
		if (!liste.isEmpty()) {
			quicksort(liste, 0, liste.size() - 1);
		}
		long finTemps = System.nanoTime();
		return (finTemps - debutTemps) / 1_000_000.0; // conversion nanosecondes -> millisecondes
	}

	public static void main(String[] args) {
		// Test de base (partie 2.1)
		ArrayList<Integer> liste = new ArrayList<>();
		Collections.addAll(liste, 7, 2, 9, 1, 5);
		quicksort(liste, 0, liste.size() - 1);
		System.out.println("Test de base : " + liste);

		// Mesures de passage à l'échelle (partie 2.2)
		int[] tailles = { 1000, 5000, 10000, 25000, 50000, 100000, 200000, 500000 };
		File csvFile = new File("TP6").isDirectory() ? new File("TP6/resultats_quicksort.csv") : new File("resultats_quicksort.csv");

		try (PrintWriter pw = new PrintWriter(new FileWriter(csvFile))) {
			pw.println("taille,quicksort_classique_ms");
			System.out.println("\n--- Relevés Quicksort classique (en ms) ---");
			for (int taille : tailles) {
				ArrayList<Integer> donnees = new ArrayList<>();
				randomInit(donnees, taille);
				double tempsMs = mesurerQuicksort(donnees);
				if (!estTrie(donnees)) {
					throw new AssertionError("La liste n'est pas triée pour taille = " + taille);
				}
				System.out.printf(Locale.US, "taille = %7d -> %.3f ms%n", taille, tempsMs);
				pw.printf(Locale.US, "%d,%.3f%n", taille, tempsMs);
			}
			System.out.println("Résultats enregistrés dans " + csvFile.getPath());
		} catch (IOException e) {
			System.err.println("Erreur d'écriture CSV : " + e.getMessage());
		}
	}
}
