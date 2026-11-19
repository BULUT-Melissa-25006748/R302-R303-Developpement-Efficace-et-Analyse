package tp6;

public class TriABulles {
	private Node header;
	private Node trailer;
	private int size;

	private static class Node {
		private int element;
		private Node prev;
		private Node next;

		public Node(int element, Node prev, Node next) {
			this.element = element;
			this.prev = prev;
			this.next = next;
		}
	}

	public TriABulles() {
		this.header = null;
		this.trailer = null;
		this.size = 0;
	}

	public void addLast(int element) {
		Node newNode = new Node(element, trailer, null);
		if (size == 0) {
			header = newNode;
		} else {
			trailer.next = newNode;
		}
		trailer = newNode;
		size++;
	}

	public int size() {
		return size;
	}

	// Tri à bulles directement sur la liste doublement chaînée
	public void triABulles() {
		if (header == null || header.next == null) {
			return;
		}

		boolean echange;
		Node limite = null; // dernier élément déjà bien placé

		do {
			echange = false;
			Node courant = header;

			while (courant.next != limite) {
				if (courant.element > courant.next.element) {
					int tmp = courant.element;
					courant.element = courant.next.element;
					courant.next.element = tmp;
					echange = true;
				}
				courant = courant.next;
			}
			limite = courant;
		} while (echange);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("[");
		Node courant = header;
		while (courant != null) {
			sb.append(courant.element);
			if (courant.next != null) {
				sb.append(" <-> ");
			}
			courant = courant.next;
		}
		sb.append("]");
		return sb.toString();
	}

	public static void main(String[] args) {
		TriABulles liste = new TriABulles();
		int[] valeurs = { 42, 7, 19, 3, 25, 7, 1, 14 };
		for (int v : valeurs) {
			liste.addLast(v);
		}
		System.out.println("Avant tri à bulles : " + liste);
		liste.triABulles();
		System.out.println("Après tri à bulles : " + liste);

		// Liste déjà triée
		TriABulles dejaTriee = new TriABulles();
		for (int v : new int[] { 1, 2, 3, 4, 5 }) {
			dejaTriee.addLast(v);
		}
		dejaTriee.triABulles();
		System.out.println("Déjà triée : " + dejaTriee);

		// Liste inversée
		TriABulles inversee = new TriABulles();
		for (int v : new int[] { 9, 7, 5, 3, 1 }) {
			inversee.addLast(v);
		}
		inversee.triABulles();
		System.out.println("Inversée triée : " + inversee);

		// Cas limites : 1 élément et vide
		TriABulles unSeul = new TriABulles();
		unSeul.addLast(99);
		unSeul.triABulles();
		System.out.println("Un seul élément : " + unSeul);

		TriABulles vide = new TriABulles();
		vide.triABulles();
		System.out.println("Vide : " + vide);
	}
}
