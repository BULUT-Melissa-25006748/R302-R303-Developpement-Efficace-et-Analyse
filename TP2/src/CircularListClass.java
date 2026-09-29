public class CircularListClass {
	private Node tail;
	private int size;

	private static class Node {
		private Integer element;
		private Node next;

		public Node(Integer element, Node next) {
			this.element = element;
			this.next = next;
		}
	}

	public CircularListClass() {
		this.tail = null;
		this.size = 0;
	}

	private CircularListClass(Node tail, int size) {
		this.tail = tail;
		this.size = size;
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
		return tail.next.element;
	}

	public Integer last() {
		if (isEmpty()) {
			return null;
		}
		return tail.element;
	}

	public void rotate() {
		if (tail != null) {
			tail = tail.next;
		}
	}

	public void addFirst(Integer element) {
		if (isEmpty()) {
			tail = new Node(element, null);
			tail.next = tail;
		} else {
			Node newNode = new Node(element, tail.next);
			tail.next = newNode;
		}
		size++;
	}

	public void addLast(Integer element) {
		addFirst(element);
		tail = tail.next;
	}

	public Integer removeFirst() {
		if (isEmpty()) {
			return null;
		}
		Node head = tail.next;
		if (head == tail) {
			tail = null;
		} else {
			tail.next = head.next;
		}
		size--;
		return head.element;
	}

	// Partie 1.4 - Q1 : compter le nombre de noeuds par parcours des liens uniquement
	public int compterNoeuds() {
		if (tail == null) {
			return 0;
		}
		int compteur = 1;
		Node courant = tail.next;
		while (courant != tail) {
			compteur++;
			courant = courant.next;
		}
		return compteur;
	}

	// Partie 2 - Q2 : diviser une liste circulaire de taille paire en 2 listes circulaires de moitié de taille
	public CircularListClass[] diviserEnDeux() {
		int n = compterNoeuds();
		if (n % 2 != 0) {
			throw new IllegalStateException("La liste doit contenir un nombre pair de noeuds (taille = " + n + ")");
		}
		if (n == 0) {
			return new CircularListClass[] { new CircularListClass(), new CircularListClass() };
		}

		int moitie = n / 2;
		Node head1 = tail.next;
		Node mid = head1;
		for (int i = 1; i < moitie; i++) {
			mid = mid.next;
		}

		Node head2 = mid.next;
		Node tail2 = tail;

		// Fermeture des deux cercles
		mid.next = head1;
		tail2.next = head2;

		CircularListClass liste1 = new CircularListClass(mid, moitie);
		CircularListClass liste2 = new CircularListClass(tail2, moitie);

		// La liste d'origine est vidée car ses noeuds ont été répartis
		this.tail = null;
		this.size = 0;

		return new CircularListClass[] { liste1, liste2 };
	}

	@Override
	public String toString() {
		if (isEmpty()) {
			return "[]";
		}
		StringBuilder sb = new StringBuilder("[");
		Node courant = tail.next;
		do {
			sb.append(courant.element);
			courant = courant.next;
			if (courant != tail.next) {
				sb.append(" -> ");
			}
		} while (courant != tail.next);
		sb.append(" -> (retour tête)]");
		return sb.toString();
	}

	public static void main(String[] args) {
		CircularListClass circulaire = new CircularListClass();
		circulaire.addLast(10);
		circulaire.addLast(20);
		circulaire.addLast(30);
		circulaire.addLast(40);
		circulaire.addLast(50);
		circulaire.addLast(60);

		System.out.println("Liste circulaire : " + circulaire);
		System.out.println("compterNoeuds() : " + circulaire.compterNoeuds());

		circulaire.rotate();
		System.out.println("Après rotate() : " + circulaire);

		CircularListClass[] moities = circulaire.diviserEnDeux();
		System.out.println("Moitié 1 : " + moities[0] + " (noeuds = " + moities[0].compterNoeuds() + ")");
		System.out.println("Moitié 2 : " + moities[1] + " (noeuds = " + moities[1].compterNoeuds() + ")");

		// Test avec 2 éléments
		CircularListClass petite = new CircularListClass();
		petite.addLast(1);
		petite.addLast(2);
		CircularListClass[] m2 = petite.diviserEnDeux();
		System.out.println("Division de [1, 2] -> " + m2[0] + " et " + m2[1]);
	}
}
