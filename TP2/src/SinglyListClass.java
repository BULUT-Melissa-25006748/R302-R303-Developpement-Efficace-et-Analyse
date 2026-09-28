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
	}
}
