import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public class MyLinkedList<T> implements List<T> {
	private Node<T> header;
	private Node<T> trailer;
	private int size;

	private static class Node<T> {
		private T element;
		private Node<T> prev;
		private Node<T> next;

		public Node(T element, Node<T> prev, Node<T> next) {
			this.element = element;
			this.prev = prev;
			this.next = next;
		}
	}

	public MyLinkedList() {
		this.header = null;
		this.trailer = null;
		this.size = 0;
	}

	@Override
	public int size() {
		return size;
	}

	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	public void addFirst(T e) {
		Node<T> newNode = new Node<>(e, null, header);
		if (isEmpty()) {
			trailer = newNode;
		} else {
			header.prev = newNode;
		}
		header = newNode;
		size++;
	}

	public void addLast(T e) {
		Node<T> newNode = new Node<>(e, trailer, null);
		if (isEmpty()) {
			header = newNode;
		} else {
			trailer.next = newNode;
		}
		trailer = newNode;
		size++;
	}

	public T getFirst() {
		if (isEmpty()) {
			throw new NoSuchElementException("Liste vide");
		}
		return header.element;
	}

	public T getLast() {
		if (isEmpty()) {
			throw new NoSuchElementException("Liste vide");
		}
		return trailer.element;
	}

	public T removeFirst() {
		if (isEmpty()) {
			throw new NoSuchElementException("Liste vide");
		}
		T elem = header.element;
		header = header.next;
		size--;
		if (isEmpty()) {
			trailer = null;
		} else {
			header.prev = null;
		}
		return elem;
	}

	public T removeLast() {
		if (isEmpty()) {
			throw new NoSuchElementException("Liste vide");
		}
		T elem = trailer.element;
		trailer = trailer.prev;
		size--;
		if (isEmpty()) {
			header = null;
		} else {
			trailer.next = null;
		}
		return elem;
	}

	private Node<T> getNode(int index) {
		if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException("Index : " + index + ", taille : " + size);
		}
		Node<T> courant;
		if (index < size / 2) {
			courant = header;
			for (int i = 0; i < index; i++) {
				courant = courant.next;
			}
		} else {
			courant = trailer;
			for (int i = size - 1; i > index; i--) {
				courant = courant.prev;
			}
		}
		return courant;
	}

	private T unlink(Node<T> node) {
		T element = node.element;
		if (node.prev == null) {
			header = node.next;
		} else {
			node.prev.next = node.next;
		}
		if (node.next == null) {
			trailer = node.prev;
		} else {
			node.next.prev = node.prev;
		}
		size--;
		return element;
	}

	@Override
	public boolean add(T e) {
		addLast(e);
		return true;
	}

	@Override
	public void add(int index, T element) {
		if (index < 0 || index > size) {
			throw new IndexOutOfBoundsException("Index : " + index + ", taille : " + size);
		}
		if (index == 0) {
			addFirst(element);
		} else if (index == size) {
			addLast(element);
		} else {
			Node<T> cible = getNode(index);
			Node<T> newNode = new Node<>(element, cible.prev, cible);
			cible.prev.next = newNode;
			cible.prev = newNode;
			size++;
		}
	}

	@Override
	public T get(int index) {
		return getNode(index).element;
	}

	@Override
	public T set(int index, T element) {
		Node<T> node = getNode(index);
		T ancien = node.element;
		node.element = element;
		return ancien;
	}

	@Override
	public T remove(int index) {
		return unlink(getNode(index));
	}

	@Override
	public boolean remove(Object o) {
		Node<T> courant = header;
		while (courant != null) {
			if (Objects.equals(courant.element, o)) {
				unlink(courant);
				return true;
			}
			courant = courant.next;
		}
		return false;
	}

	@Override
	public void clear() {
		header = null;
		trailer = null;
		size = 0;
	}

	@Override
	public int indexOf(Object o) {
		int idx = 0;
		Node<T> courant = header;
		while (courant != null) {
			if (Objects.equals(courant.element, o)) {
				return idx;
			}
			courant = courant.next;
			idx++;
		}
		return -1;
	}

	@Override
	public int lastIndexOf(Object o) {
		int idx = size - 1;
		Node<T> courant = trailer;
		while (courant != null) {
			if (Objects.equals(courant.element, o)) {
				return idx;
			}
			courant = courant.prev;
			idx--;
		}
		return -1;
	}

	@Override
	public boolean contains(Object o) {
		return indexOf(o) != -1;
	}

	@Override
	public boolean containsAll(Collection<?> c) {
		for (Object o : c) {
			if (!contains(o)) {
				return false;
			}
		}
		return true;
	}

	@Override
	public boolean addAll(Collection<? extends T> c) {
		boolean modifie = false;
		for (T elem : c) {
			addLast(elem);
			modifie = true;
		}
		return modifie;
	}

	@Override
	public boolean addAll(int index, Collection<? extends T> c) {
		if (index < 0 || index > size) {
			throw new IndexOutOfBoundsException("Index : " + index + ", taille : " + size);
		}
		boolean modifie = false;
		int pos = index;
		for (T elem : c) {
			add(pos++, elem);
			modifie = true;
		}
		return modifie;
	}

	@Override
	public boolean removeAll(Collection<?> c) {
		boolean modifie = false;
		Node<T> courant = header;
		while (courant != null) {
			Node<T> suivant = courant.next;
			if (c.contains(courant.element)) {
				unlink(courant);
				modifie = true;
			}
			courant = suivant;
		}
		return modifie;
	}

	@Override
	public boolean retainAll(Collection<?> c) {
		boolean modifie = false;
		Node<T> courant = header;
		while (courant != null) {
			Node<T> suivant = courant.next;
			if (!c.contains(courant.element)) {
				unlink(courant);
				modifie = true;
			}
			courant = suivant;
		}
		return modifie;
	}

	@Override
	public Object[] toArray() {
		Object[] tab = new Object[size];
		Node<T> courant = header;
		int i = 0;
		while (courant != null) {
			tab[i++] = courant.element;
			courant = courant.next;
		}
		return tab;
	}

	@SuppressWarnings("unchecked")
	@Override
	public <E> E[] toArray(E[] a) {
		if (a.length < size) {
			a = (E[]) java.lang.reflect.Array.newInstance(a.getClass().getComponentType(), size);
		}
		Node<T> courant = header;
		int i = 0;
		while (courant != null) {
			a[i++] = (E) courant.element;
			courant = courant.next;
		}
		if (a.length > size) {
			a[size] = null;
		}
		return a;
	}

	@Override
	public Iterator<T> iterator() {
		return listIterator(0);
	}

	@Override
	public ListIterator<T> listIterator() {
		return listIterator(0);
	}

	@Override
	public ListIterator<T> listIterator(int index) {
		if (index < 0 || index > size) {
			throw new IndexOutOfBoundsException("Index : " + index + ", taille : " + size);
		}
		return new MyListIterator(index);
	}

	private class MyListIterator implements ListIterator<T> {
		private Node<T> nextNode;
		private Node<T> lastReturned;
		private int nextIndex;

		public MyListIterator(int index) {
			this.nextIndex = index;
			this.nextNode = (index == size) ? null : getNode(index);
			this.lastReturned = null;
		}

		@Override
		public boolean hasNext() {
			return nextIndex < size;
		}

		@Override
		public T next() {
			if (!hasNext()) {
				throw new NoSuchElementException();
			}
			lastReturned = nextNode;
			nextNode = nextNode.next;
			nextIndex++;
			return lastReturned.element;
		}

		@Override
		public boolean hasPrevious() {
			return nextIndex > 0;
		}

		@Override
		public T previous() {
			if (!hasPrevious()) {
				throw new NoSuchElementException();
			}
			nextNode = (nextNode == null) ? trailer : nextNode.prev;
			lastReturned = nextNode;
			nextIndex--;
			return lastReturned.element;
		}

		@Override
		public int nextIndex() {
			return nextIndex;
		}

		@Override
		public int previousIndex() {
			return nextIndex - 1;
		}

		@Override
		public void remove() {
			if (lastReturned == null) {
				throw new IllegalStateException();
			}
			Node<T> apres = lastReturned.next;
			unlink(lastReturned);
			if (nextNode == lastReturned) {
				nextNode = apres;
			} else {
				nextIndex--;
			}
			lastReturned = null;
		}

		@Override
		public void set(T e) {
			if (lastReturned == null) {
				throw new IllegalStateException();
			}
			lastReturned.element = e;
		}

		@Override
		public void add(T e) {
			lastReturned = null;
			if (nextNode == null) {
				addLast(e);
			} else {
				MyLinkedList.this.add(nextIndex, e);
			}
			nextIndex++;
		}
	}

	@Override
	public List<T> subList(int fromIndex, int toIndex) {
		if (fromIndex < 0 || toIndex > size || fromIndex > toIndex) {
			throw new IndexOutOfBoundsException("Bornes invalides : [" + fromIndex + ", " + toIndex + "]");
		}
		MyLinkedList<T> sousListe = new MyLinkedList<>();
		Node<T> courant = (fromIndex == size) ? null : getNode(fromIndex);
		for (int i = fromIndex; i < toIndex; i++) {
			sousListe.addLast(courant.element);
			courant = courant.next;
		}
		return sousListe;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof List<?>)) {
			return false;
		}
		List<?> autre = (List<?>) obj;
		if (this.size != autre.size()) {
			return false;
		}
		Iterator<T> it1 = this.iterator();
		Iterator<?> it2 = autre.iterator();
		while (it1.hasNext()) {
			if (!Objects.equals(it1.next(), it2.next())) {
				return false;
			}
		}
		return true;
	}

	@Override
	public int hashCode() {
		int hash = 1;
		for (T elem : this) {
			hash = 31 * hash + (elem == null ? 0 : elem.hashCode());
		}
		return hash;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("[");
		Node<T> courant = header;
		while (courant != null) {
			sb.append(courant.element);
			if (courant.next != null) {
				sb.append(", ");
			}
			courant = courant.next;
		}
		sb.append("]");
		return sb.toString();
	}
}
