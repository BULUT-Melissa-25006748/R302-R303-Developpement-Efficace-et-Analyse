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

	// Partie 2.1 : partitionnement et Quicksort de base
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

	// Partie 2.3.2 : Heuristique médiane-de-trois (tête, milieu, queue)
	public static int indexMedianeDeTrois(ArrayList<Integer> liste, int debut, int fin) {
		int milieu = debut + (fin - debut) / 2;
		int a = liste.get(debut);
		int b = liste.get(milieu);
		int c = liste.get(fin);

		if ((a <= b && b <= c) || (c <= b && b <= a)) {
			return milieu;
		} else if ((b <= a && a <= c) || (c <= a && a <= b)) {
			return debut;
		} else {
			return fin;
		}
	}

	public static int partitionMedianeDeTrois(ArrayList<Integer> liste, int debut, int fin) {
		int indexPivot = indexMedianeDeTrois(liste, debut, fin);
		Collections.swap(liste, indexPivot, fin);
		return partition(liste, debut, fin);
	}

	public static void quicksortMedianeDeTrois(ArrayList<Integer> liste, int debut, int fin) {
		if (debut < fin) {
			int indexPivot = partitionMedianeDeTrois(liste, debut, fin);
			quicksortMedianeDeTrois(liste, debut, indexPivot - 1);
			quicksortMedianeDeTrois(liste, indexPivot + 1, fin);
		}
	}

	// Partie 2.3.2 (Q3) : Généralisation de l'heuristique à k > 3 valeurs régulièrement réparties
	public static int indexMedianeDeK(ArrayList<Integer> liste, int debut, int fin, int k) {
		int longueur = fin - debut + 1;
		if (k < 3 || longueur < k) {
			return indexMedianeDeTrois(liste, debut, fin);
		}

		int[] indices = new int[k];
		for (int i = 0; i < k; i++) {
			indices[i] = debut + (int) (((long) i * (fin - debut)) / (k - 1));
		}

		// Tri par insertion des k indices selon leur valeur dans la liste
		for (int i = 1; i < k; i++) {
			int idxCourant = indices[i];
			int valCourante = liste.get(idxCourant);
			int j = i - 1;
			while (j >= 0 && liste.get(indices[j]) > valCourante) {
				indices[j + 1] = indices[j];
				j--;
			}
			indices[j + 1] = idxCourant;
		}
		return indices[k / 2];
	}

	public static int partitionMedianeDeK(ArrayList<Integer> liste, int debut, int fin, int k) {
		int indexPivot = indexMedianeDeK(liste, debut, fin, k);
		Collections.swap(liste, indexPivot, fin);
		return partition(liste, debut, fin);
	}

	public static void quicksortMedianeDeK(ArrayList<Integer> liste, int debut, int fin, int k) {
		if (debut < fin) {
			int indexPivot = partitionMedianeDeK(liste, debut, fin, k);
			quicksortMedianeDeK(liste, debut, indexPivot - 1, k);
			quicksortMedianeDeK(liste, indexPivot + 1, fin, k);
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
		return (System.nanoTime() - debutTemps) / 1_000_000.0;
	}

	public static double mesurerQuicksortRandomise(ArrayList<Integer> liste) {
		long debutTemps = System.nanoTime();
		if (!liste.isEmpty()) {
			quicksortRandomise(liste, 0, liste.size() - 1);
		}
		return (System.nanoTime() - debutTemps) / 1_000_000.0;
	}

	public static double mesurerQuicksortMedianeDeTrois(ArrayList<Integer> liste) {
		long debutTemps = System.nanoTime();
		if (!liste.isEmpty()) {
			quicksortMedianeDeTrois(liste, 0, liste.size() - 1);
		}
		return (System.nanoTime() - debutTemps) / 1_000_000.0;
	}

	public static double mesurerQuicksortMedianeDeK(ArrayList<Integer> liste, int k) {
		long debutTemps = System.nanoTime();
		if (!liste.isEmpty()) {
			quicksortMedianeDeK(liste, 0, liste.size() - 1, k);
		}
		return (System.nanoTime() - debutTemps) / 1_000_000.0;
	}

	public static void main(String[] args) {
		// Test de base (partie 2.1)
		ArrayList<Integer> liste = new ArrayList<>();
		Collections.addAll(liste, 7, 2, 9, 1, 5);
		quicksort(liste, 0, liste.size() - 1);
		System.out.println("Test de base : " + liste);

		// Chauffe JVM pour des mesures plus stables
		ArrayList<Integer> warmup = new ArrayList<>();
		randomInit(warmup, 10000);
		quicksort(new ArrayList<>(warmup), 0, warmup.size() - 1);
		quicksortRandomise(new ArrayList<>(warmup), 0, warmup.size() - 1);
		quicksortMedianeDeTrois(new ArrayList<>(warmup), 0, warmup.size() - 1);
		quicksortMedianeDeK(new ArrayList<>(warmup), 0, warmup.size() - 1, 5);

		// Comparaison sur séquences aléatoires (parties 2.2 et 2.3)
		int[] tailles = { 1000, 5000, 10000, 25000, 50000, 100000, 200000, 500000 };
		File csvFile = new File("TP6").isDirectory() ? new File("TP6/resultats_quicksort.csv") : new File("resultats_quicksort.csv");

		try (PrintWriter pw = new PrintWriter(new FileWriter(csvFile))) {
			pw.println("taille,classique_ms,randomise_ms,mediane3_ms,mediane5_ms,mediane9_ms");
			System.out.println("\n--- Comparaison sur données aléatoires (en ms) ---");
			System.out.printf("%-8s | %-10s | %-10s | %-10s | %-10s | %-10s%n",
					"Taille", "Classique", "Randomisé", "Médiane 3", "Médiane 5", "Médiane 9");

			for (int taille : tailles) {
				ArrayList<Integer> base = new ArrayList<>();
				randomInit(base, taille);

				ArrayList<Integer> c1 = new ArrayList<>(base);
				ArrayList<Integer> c2 = new ArrayList<>(base);
				ArrayList<Integer> c3 = new ArrayList<>(base);
				ArrayList<Integer> c4 = new ArrayList<>(base);
				ArrayList<Integer> c5 = new ArrayList<>(base);

				double t1 = mesurerQuicksort(c1);
				double t2 = mesurerQuicksortRandomise(c2);
				double t3 = mesurerQuicksortMedianeDeTrois(c3);
				double t4 = mesurerQuicksortMedianeDeK(c4, 5);
				double t5 = mesurerQuicksortMedianeDeK(c5, 9);

				if (!estTrie(c1) || !estTrie(c2) || !estTrie(c3) || !estTrie(c4) || !estTrie(c5)) {
					throw new AssertionError("Erreur de tri pour taille = " + taille);
				}

				System.out.printf(Locale.US, "%8d | %10.3f | %10.3f | %10.3f | %10.3f | %10.3f%n",
						taille, t1, t2, t3, t4, t5);
				pw.printf(Locale.US, "%d,%.3f,%.3f,%.3f,%.3f,%.3f%n", taille, t1, t2, t3, t4, t5);
			}
			System.out.println("Résultats enregistrés dans " + csvFile.getPath());
		} catch (IOException e) {
			System.err.println("Erreur d'écriture CSV : " + e.getMessage());
		}

		// Comparaison sur un cas défavorable : liste déjà triée (taille 5000)
		ArrayList<Integer> dejaTriee = new ArrayList<>();
		for (int i = 0; i < 5000; i++) {
			dejaTriee.add(i);
		}
		double tClassiqueTrie = mesurerQuicksort(new ArrayList<>(dejaTriee));
		double tRandomiseTrie = mesurerQuicksortRandomise(new ArrayList<>(dejaTriee));
		double tMed3Trie = mesurerQuicksortMedianeDeTrois(new ArrayList<>(dejaTriee));
		double tMed5Trie = mesurerQuicksortMedianeDeK(new ArrayList<>(dejaTriee), 5);

		System.out.println("\n--- Cas défavorable : liste déjà triée (taille = 5000) ---");
		System.out.printf(Locale.US, "Classique : %.3f ms | Randomisé : %.3f ms | Médiane 3 : %.3f ms | Médiane 5 : %.3f ms%n",
				tClassiqueTrie, tRandomiseTrie, tMed3Trie, tMed5Trie);
	}
}
