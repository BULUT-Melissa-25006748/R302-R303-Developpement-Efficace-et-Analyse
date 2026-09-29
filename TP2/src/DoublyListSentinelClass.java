public class DoublyListSentinelClass {
	private Node header;  // sentinelle de tête
	private Node trailer; // sentinelle de queue
	private int size;

	private static class Node {
		private Integer element;
		private Node prev;
		private Node next;

		public Node(Integer element, Node prev, Node next) {
			this.element = element;
			this.prev = prev;
			this.next = next;
		}
	}

	public DoublyListSentinelClass() {
		this.header = new Node(null, null, null);
		this.trailer = new Node(null, header, null);
		this.header.next = this.trailer;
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
		return header.next.element;
	}

	public Integer last() {
		if (isEmpty()) {
			return null;
		}
		return trailer.prev.element;
	}

	private void addBetween(Integer element, Node predecesseur, Node successeur) {
		Node newNode = new Node(element, predecesseur, successeur);
		predecesseur.next = newNode;
		successeur.prev = newNode;
		size++;
	}

	private Integer remove(Node node) {
		Node predecesseur = node.prev;
		Node successeur = node.next;
		predecesseur.next = successeur;
		successeur.prev = predecesseur;
		size--;
		return node.element;
	}

	public void addFirst(Integer element) {
		addBetween(element, header, header.next);
	}

	public void addLast(Integer element) {
		addBetween(element, trailer.prev, trailer);
	}

	public Integer removeFirst() {
		if (isEmpty()) {
			return null;
		}
		return remove(header.next);
	}

	public Integer removeLast() {
		if (isEmpty()) {
			return null;
		}
		return remove(trailer.prev);
	}

	// Partie 2 - Q5 : concatène deux listes à sentinelles L et M en une seule liste L' en O(1)
	public static DoublyListSentinelClass concatener(DoublyListSentinelClass l, DoublyListSentinelClass m) {
		DoublyListSentinelClass resultat = new DoublyListSentinelClass();

		if (l.isEmpty() && m.isEmpty()) {
			return resultat;
		}

		if (l.isEmpty()) {
			resultat.header.next = m.header.next;
			m.header.next.prev = resultat.header;
			resultat.trailer.prev = m.trailer.prev;
			m.trailer.prev.next = resultat.trailer;
			resultat.size = m.size;
		} else if (m.isEmpty()) {
			resultat.header.next = l.header.next;
			l.header.next.prev = resultat.header;
			resultat.trailer.prev = l.trailer.prev;
			l.trailer.prev.next = resultat.trailer;
			resultat.size = l.size;
		} else {
			// On relie le début de L au header de L', la fin de L au début de M, et la fin de M au trailer de L'
			resultat.header.next = l.header.next;
			l.header.next.prev = resultat.header;

			l.trailer.prev.next = m.header.next;
			m.header.next.prev = l.trailer.prev;

			resultat.trailer.prev = m.trailer.prev;
			m.trailer.prev.next = resultat.trailer;

			resultat.size = l.size + m.size;
		}

		// Réinitialisation des deux listes d'origine désormais fusionnées dans L'
		l.header.next = l.trailer;
		l.trailer.prev = l.header;
		l.size = 0;

		m.header.next = m.trailer;
		m.trailer.prev = m.header;
		m.size = 0;

		return resultat;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("[");
		Node courant = header.next;
		while (courant != trailer) {
			sb.append(courant.element);
			if (courant.next != trailer) {
				sb.append(" <-> ");
			}
			courant = courant.next;
		}
		sb.append("]");
		return sb.toString();
	}

	public static void main(String[] args) {
		DoublyListSentinelClass l = new DoublyListSentinelClass();
		l.addLast(1);
		l.addLast(2);
		l.addLast(3);
		l.addFirst(0);
		System.out.println("Liste L : " + l + " (first=" + l.first() + ", last=" + l.last() + ", size=" + l.size() + ")");
		System.out.println("removeFirst(L) : " + l.removeFirst());

		DoublyListSentinelClass m = new DoublyListSentinelClass();
		m.addLast(4);
		m.addLast(5);
		m.addLast(6);
		System.out.println("Liste M : " + m + " (size=" + m.size() + ")");

		DoublyListSentinelClass lPrime = DoublyListSentinelClass.concatener(l, m);
		System.out.println("Concaténation L' = L + M : " + lPrime + " (size=" + lPrime.size() + ")");
		System.out.println("removeLast(L') : " + lPrime.removeLast() + " -> " + lPrime);

		// Test concaténation avec une liste vide
		DoublyListSentinelClass vide = new DoublyListSentinelClass();
		DoublyListSentinelClass lPrime2 = DoublyListSentinelClass.concatener(vide, lPrime);
		System.out.println("Concaténation vide + L' : " + lPrime2 + " (size=" + lPrime2.size() + ")");
	}
}
