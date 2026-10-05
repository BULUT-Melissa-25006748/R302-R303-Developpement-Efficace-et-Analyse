package arbres;

import java.util.EmptyStackException;
import java.util.Objects;

public class MaPile<T> {	    
	private static class Node<T> {        
		private T value;        
		private Node<T> next;
        
    public Node(T value, Node<T> next) {            
	    this.value = value;            
	    this.next = next;       
	    }    
	}
	 private Node<T> top = null;    
	 private int size = 0;
	    
	 public T empiler(T value) {        
		 top = new Node<>(value, top);        
		 size++;        
		 return value;    
	  }
	  
	  public T depiler() {        
		  if (isEmpty())         
		  {        	
			  throw new EmptyStackException();        
		  }        
		  T value = top.value;        
		  top = top.next;        
		  size--;        
		  return value;    
	  }
	  
	  public T first() {        
		  if (isEmpty())         
		  {        	
			  throw new EmptyStackException();        
		  }        
		  return top.value;    
	  }
	  
	  public T peek() {
		  return first();
	  }
	    
	  public boolean isEmpty() {        
		  return top == null;    
	  }
		
	  public int size() {        
		  return size;    
	  }
	  
	  // Inspiré de java.util.Stack.search : distance 1-based depuis le sommet, -1 si absent
	  public int search(Object o) {
		  int pos = 1;
		  Node<T> courant = top;
		  while (courant != null) {
			  if (Objects.equals(courant.value, o)) {
				  return pos;
			  }
			  courant = courant.next;
			  pos++;
		  }
		  return -1;
	  }
	  
	  @Override
	  public String toString() {
		  StringBuilder sb = new StringBuilder("[sommet -> ");
		  Node<T> courant = top;
		  while (courant != null) {
			  sb.append(courant.value);
			  if (courant.next != null) {
				  sb.append(", ");
			  }
			  courant = courant.next;
		  }
		  sb.append("]");
		  return sb.toString();
	  }
	  
	  public static void main(String[] args) {
		  MaPile<String> pile = new MaPile<>();
		  System.out.println("Pile vide ? " + pile.isEmpty());
		  pile.empiler("A");
		  pile.empiler("B");
		  pile.empiler("C");
		  System.out.println("Pile : " + pile + " (taille = " + pile.size() + ")");
		  System.out.println("Sommet (peek) : " + pile.peek());
		  System.out.println("Position de A : " + pile.search("A") + ", Z : " + pile.search("Z"));
		  System.out.println("Dépilé : " + pile.depiler());
		  System.out.println("Après dépilement : " + pile);
	  }
	}