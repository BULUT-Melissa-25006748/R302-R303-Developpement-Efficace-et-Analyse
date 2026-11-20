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

	// Partie 2.3.1 : Quicksort randomisé (choix aléatoire du pivot)
	public static int partitionRandomise(ArrayList<Integer> liste, int debut, int fin) {
		int indexAleatoire = debut + RANDOM.nextInt(fin - debut + 1);
		Collections.swap(liste, indexAleatoire, fin);
		return partition(liste, debut, fin);
	}

	public static void quicksortRandomise(ArrayList<Integer> liste, int debut, int fin) {
		if (debut < fin) {
			int indexPivot = partitionRandomise(liste, debut, fin);
			quicksortRandomise(liste, debut, indexPivot - 1);
			quicksortRandomise(liste, indexPivot + 1, fin);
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

	public static double mesurerQuicksortRandomise(ArrayList<Integer> liste) {
		long debutTemps = System.nanoTime();
		if (!liste.isEmpty()) {
			quicksortRandomise(liste, 0, liste.size() - 1);
		}
		long finTemps = System.nanoTime();
		return (finTemps - debutTemps) / 1_000_000.0;
	}

	public static void main(String[] args) {
		// Test de base (partie 2.1)
		ArrayList<Integer> liste = new ArrayList<>();
		Collections.addAll(liste, 7, 2, 9, 1, 5);
		quicksort(liste, 0, liste.size() - 1);
		System.out.println("Test de base : " + liste);

		// Comparaison Quicksort classique vs randomisé (parties 2.2 et 2.3.1)
		int[] tailles = { 1000, 5000, 10000, 25000, 50000, 100000, 200000, 500000 };
		File csvFile = new File("TP6").isDirectory() ? new File("TP6/resultats_quicksort.csv") : new File("resultats_quicksort.csv");

		try (PrintWriter pw = new PrintWriter(new FileWriter(csvFile))) {
			pw.println("taille,classique_ms,randomise_ms");
			System.out.println("\n--- Comparaison Quicksort classique vs randomisé (en ms) ---");
			for (int taille : tailles) {
				ArrayList<Integer> base = new ArrayList<>();
				randomInit(base, taille);

				ArrayList<Integer> copie1 = new ArrayList<>(base);
				ArrayList<Integer> copie2 = new ArrayList<>(base);

				double tClassique = mesurerQuicksort(copie1);
				double tRandomise = mesurerQuicksortRandomise(copie2);

				if (!estTrie(copie1) || !estTrie(copie2)) {
					throw new AssertionError("Erreur de tri pour taille = " + taille);
				}
				System.out.printf(Locale.US, "taille = %7d -> classique : %7.3f ms | randomisé : %7.3f ms%n",
						taille, tClassique, tRandomise);
				pw.printf(Locale.US, "%d,%.3f,%.3f%n", taille, tClassique, tRandomise);
			}
			System.out.println("Résultats enregistrés dans " + csvFile.getPath());
		} catch (IOException e) {
			System.err.println("Erreur d'écriture CSV : " + e.getMessage());
		}
	}
}
