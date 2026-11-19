package tp6;

import java.util.ArrayList;
import java.util.Collections;

public class Quicksort {
	
	public static int partition(ArrayList<Integer> liste, int debut, int fin) {
		int pivot = liste.get(fin);
		int i = debut;
		
		for (int j = debut; j < fin; j++) {
			if (liste.get(j) <= pivot) {
				Collections.swap(liste, i, j);
				i ++;
			}
		}
		Collections.swap(liste, fin, i);
		return i;
	}

	public static void quicksort(ArrayList<Integer> liste, int debut, int fin) {
		if (debut < fin) {
			int indexPivot = partition(liste, debut, fin);
			quicksort(liste, debut , indexPivot -1);
			quicksort(liste, indexPivot +1 , fin);
		}
	}
	public static void main(String[] args) {
		ArrayList<Integer> liste = new ArrayList<>();
		Collections.addAll(liste, 7, 2, 9, 1, 5);
		quicksort(liste, 0, liste.size() - 1);
		System.out.println(liste);
		}
	}
