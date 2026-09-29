import java.util.Objects;

public class DoublyListClass {
	private Node header;
	private Node trailer;
	private int size;

	public DoublyListClass() {
		this.header = null;
		this.trailer = null;
		this.size = 0;
	}

	public int size() {
		return size;
	}

	public boolean isEmpty() {
		return size == 0;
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
		return trailer.getElement();
	}

	public void addFirst(Integer element) {
		Node newNode = new Node(element, null, header);
		if (isEmpty()) {
			trailer = newNode;
		} else {
			header.setPrev(newNode);
		}
		header = newNode;
		size++;
	}

	public void addLast(Integer element) {
		Node newNode = new Node(element, trailer, null);
		if (isEmpty()) {
			header = newNode;
		} else {
			trailer.setNext(newNode);
		}
		trailer = newNode;
		size++;
	}

	public Integer removeFirst() {
		if (isEmpty()) {
			return null;
		}
		Integer element = header.getElement();
		header = header.getNext();
		size--;
		if (isEmpty()) {
			trailer = null;
		} else {
			header.setPrev(null);
		}
		return element;
	}

	public Integer removeLast() {
		if (isEmpty()) {
			return null;
		}
		Integer element = trailer.getElement();
		trailer = trailer.getPrev();
		size--;
		if (isEmpty()) {
			header = null;
		} else {
			trailer.setNext(null);
		}
		return element;
	}

	// Partie 2 - Q3 : recherche non-récursive du milieu sans compteur (parcours des liens)
	public Integer trouverMilieu() {
		if (header == null) {
			return null;
		}
		Node gauche = header;
		Node droite = trailer;
		while (gauche != droite && gauche.getNext() != droite) {
			gauche = gauche.getNext();
			droite = droite.getPrev();
		}
		return gauche.getElement();
	}

	// Partie 1.4 - Q2 : comparaison de deux listes doublement chaînées
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof DoublyListClass)) {
			return false;
		}
		DoublyListClass autre = (DoublyListClass) obj;
		if (this.size != autre.size) {
			return false;
		}
		Node n1 = this.header;
		Node n2 = autre.header;
		while (n1 != null) {
			if (!Objects.equals(n1.getElement(), n2.getElement())) {
				return false;
			}
			n1 = n1.getNext();
			n2 = n2.getNext();
		}
		return true;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("[");
		Node courant = header;
		while (courant != null) {
			sb.append(courant.getElement());
			if (courant.getNext() != null) {
				sb.append(" <-> ");
			}
			courant = courant.getNext();
		}
		sb.append("]");
		return sb.toString();
	}

	private static class Node {
		private Integer element;
		private Node prev;
		private Node next;

		public Node(Integer element, Node prev, Node next) {
			this.element = element;
			this.prev = prev;
			this.next = next;
		}

		public Integer getElement() {
			return element;
		}

		public Node getPrev() {
			return prev;
		}

		public void setPrev(Node prev) {
			this.prev = prev;
		}

		public Node getNext() {
			return next;
		}

		public void setNext(Node next) {
			this.next = next;
		}
	}

	public static void main(String[] args) {
		DoublyListClass liste = new DoublyListClass();
		System.out.println("Vide ? " + liste.isEmpty() + ", first=" + liste.first() + ", last=" + liste.last());

		liste.addFirst(10);
		liste.addLast(20);
		liste.addLast(30);
		liste.addFirst(5);
		System.out.println("Liste : " + liste + " (taille = " + liste.size() + ")");

		System.out.println("removeFirst() : " + liste.removeFirst());
		System.out.println("removeLast() : " + liste.removeLast());
		System.out.println("Après suppressions : " + liste);

		// Tests equals()
		DoublyListClass liste2 = new DoublyListClass();
		liste2.addLast(10);
		liste2.addLast(20);

		DoublyListClass liste3 = new DoublyListClass();
		liste3.addLast(10);
		liste3.addLast(99);

		System.out.println("liste.equals(liste2) : " + liste.equals(liste2));
		System.out.println("liste.equals(liste3) : " + liste.equals(liste3));
		System.out.println("liste.equals(null) : " + liste.equals(null));

		// Tests recherche du milieu sans compteur (partie 2.3)
		DoublyListClass impaire = new DoublyListClass();
		impaire.addLast(1);
		impaire.addLast(2);
		impaire.addLast(3);
		impaire.addLast(4);
		impaire.addLast(5);
		System.out.println("Milieu de " + impaire + " : " + impaire.trouverMilieu());

		DoublyListClass paire = new DoublyListClass();
		paire.addLast(10);
		paire.addLast(20);
		paire.addLast(30);
		paire.addLast(40);
		System.out.println("Milieu de " + paire + " : " + paire.trouverMilieu());
	}
}
