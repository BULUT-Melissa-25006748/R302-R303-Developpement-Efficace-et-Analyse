public class SinglyListClass {
	private Node header;
	private int size;

	public SinglyListClass() {
		this.header = null;
		this.size = 0;
	}

	public SinglyListClass(Node header) {
		this.header = header;
		this.size = 0;
		Node tmp = header;
		while (tmp != null) {
			this.size++;
			tmp = tmp.getNext();
		}
	}

	public Integer getHeader() {
		return first();
	}

	public int size() {
		return size;
	}

	public boolean isEmpty() {
		return header == null;
	}

	public Integer first() {
		if (isEmpty()) {
			return null;
		}
		return header.getElement();
	}

	public Integer last() {
		if (isEmpty()) {
			return null;
		}
		Node tmpHeader = header;
		while (tmpHeader.getNext() != null) {
			tmpHeader = tmpHeader.getNext();
		}
		return tmpHeader.getElement();
	}

	public void addLast(Integer element) {
		Node newNode = new Node(element);
		if (header == null) {
			header = newNode;
			size++;
			return;
		}
		Node tmpHeader = header;
		while (tmpHeader.getNext() != null) {
			tmpHeader = tmpHeader.getNext();
		}
		// sur que tmpHeader pointe sur le dernier de la liste, et son suivant est null
		tmpHeader.setNext(newNode);
		size++;
	}

	public void addFirst(Integer element) {
		Node newNode = new Node(element);
		newNode.setNext(header);
		header = newNode;
		size++;
	}

	public Integer removeFirst() {
		if (isEmpty()) {
			return null;
		}
		Integer element = header.getElement();
		header = header.getNext();
		size--;
		return element;
	}

	// Partie 1.2 - Q1 : recherche de l'avant-dernier noeud
	private Node getAvantDernierNode() {
		if (header == null || header.getNext() == null) {
			return null;
		}
		Node courant = header;
		while (courant.getNext().getNext() != null) {
			courant = courant.getNext();
		}
		return courant;
	}

	public Integer avantDernier() {
		Node noeud = getAvantDernierNode();
		return (noeud == null) ? null : noeud.getElement();
	}

	// Partie 1.2 - Q2 : inversion itérative en espace constant O(1)
	public void inverser() {
		Node precedent = null;
		Node courant = header;
		Node suivant;
		while (courant != null) {
			suivant = courant.getNext();
			courant.setNext(precedent);
			precedent = courant;
			courant = suivant;
		}
		header = precedent;
	}

	// Partie 1.2 - Q3 : échange de deux noeuds x et y par leurs liens (et non leurs valeurs)
	public void echangerNoeuds(Node x, Node y) {
		if (x == null || y == null || x == y || header == null) {
			return;
		}

		// Recherche des prédécesseurs de x et y
		Node prevX = null;
		Node prevY = null;
		Node courant = header;
		boolean trouveX = (header == x);
		boolean trouveY = (header == y);

		while (courant.getNext() != null && (!trouveX || !trouveY)) {
			if (courant.getNext() == x) {
				prevX = courant;
				trouveX = true;
			}
			if (courant.getNext() == y) {
				prevY = courant;
				trouveY = true;
			}
			courant = courant.getNext();
		}

		if (!trouveX || !trouveY) {
			return;
		}

		// Cas 1 : x et y sont adjacents (x suivi directement de y)
		if (x.getNext() == y) {
			if (prevX != null) {
				prevX.setNext(y);
			} else {
				header = y;
			}
			x.setNext(y.getNext());
			y.setNext(x);
		}
		// Cas 2 : y suivi directement de x
		else if (y.getNext() == x) {
			if (prevY != null) {
				prevY.setNext(x);
			} else {
				header = x;
			}
			y.setNext(x.getNext());
			x.setNext(y);
		}
		// Cas 3 : x et y ne sont pas adjacents
		else {
			if (prevX != null) {
				prevX.setNext(y);
			} else {
				header = y;
			}
			if (prevY != null) {
				prevY.setNext(x);
			} else {
				header = x;
			}
			Node tmp = x.getNext();
			x.setNext(y.getNext());
			y.setNext(tmp);
		}
	}

	private Node getNodeAt(int index) {
		if (index < 0 || index >= size) {
			return null;
		}
		Node courant = header;
		for (int i = 0; i < index; i++) {
			courant = courant.getNext();
		}
		return courant;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("[");
		Node tmp = header;
		while (tmp != null) {
			sb.append(tmp.getElement());
			if (tmp.getNext() != null) {
				sb.append(" -> ");
			}
			tmp = tmp.getNext();
		}
		sb.append("]");
		return sb.toString();
	}

	private static class Node {
		private Integer element;
		private Node next;

		public Node(Integer element) {
			this.element = element;
			this.next = null;
		}

		public Node getNext() {
			return next;
		}

		public void setNext(Node next) {
			this.next = next;
		}

		public Integer getElement() {
			return element;
		}

		public void setElement(Integer element) {
			this.element = element;
		}

		@Override
		public String toString() {
			return String.valueOf(element);
		}
	}

	public static void main(String[] args) {
		SinglyListClass maListe = new SinglyListClass();
		System.out.println("Liste vide ? " + maListe.isEmpty() + ", taille = " + maListe.size());
		System.out.println("first() sur vide : " + maListe.first());
		System.out.println("last() sur vide : " + maListe.last());
		System.out.println("removeFirst() sur vide : " + maListe.removeFirst());

		maListe.addLast(4);
		maListe.addLast(8);
		maListe.addFirst(2);
		maListe.addLast(15);
		System.out.println("Liste : " + maListe + " (taille = " + maListe.size() + ")");
		System.out.println("first() : " + maListe.first() + ", last() : " + maListe.last());

		System.out.println("removeFirst() : " + maListe.removeFirst());
		System.out.println("Après suppression : " + maListe + " (taille = " + maListe.size() + ")");

		// Tests partie 1.2
		maListe.addLast(23);
		maListe.addLast(42);
		System.out.println("\n--- Tests partie 1.2 ---");
		System.out.println("Liste actuelle : " + maListe);
		System.out.println("Avant-dernier élément : " + maListe.avantDernier());

		maListe.inverser();
		System.out.println("Après inversion : " + maListe);

		// Echange non-adjacents incluant la tête (index 0 et 3)
		Node n0 = maListe.getNodeAt(0);
		Node n3 = maListe.getNodeAt(3);
		maListe.echangerNoeuds(n0, n3);
		System.out.println("Echange tête (42) et index 3 (8) : " + maListe);
		System.out.println("Vérif lien (nouvelle tête == n3) : " + (maListe.getNodeAt(0) == n3));

		// Echange adjacents en tête (index 0 et 1)
		maListe.echangerNoeuds(maListe.getNodeAt(0), maListe.getNodeAt(1));
		System.out.println("Echange adjacents en tête : " + maListe);

		// Echange adjacents au milieu (index 2 et 1, ordre inversé)
		maListe.echangerNoeuds(maListe.getNodeAt(2), maListe.getNodeAt(1));
		System.out.println("Echange adjacents au milieu (ordre y, x) : " + maListe);
	}
}
