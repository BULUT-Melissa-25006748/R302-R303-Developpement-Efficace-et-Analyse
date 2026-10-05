package arbres;

import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class ArbreNAire<T> {	
	private T value;	
	private List<ArbreNAire<T>> children;		
	
	public ArbreNAire(T value) {		
		this.value = value;		
		this.children = new ArrayList<>();	
	}		
	
	public T getValue() {		
		return value;
	}		
	
	public void setValue(T value) {
		this.value = value;
	}
	
	public List<ArbreNAire<T>> getChildren() {		
		return children;	
	}		
	
	public boolean estFeuille() {
		return this.children.isEmpty();
	}
	
	public int taille() {
		int total = 1;
		for (ArbreNAire<T> child : this.children) {
			total += child.taille();
		}
		return total;
	}
	
	public ArbreNAire<T> ajoutChild(ArbreNAire<T> child){	
		if (child != null) {
			this.children.add(child);
		}
		return child;
	}		
	
	public String parcoursPrefixe() {        
		StringBuilder sb = new StringBuilder();        
		sb.append(this.value).append(" ");        
		for (ArbreNAire<T> child : this.children) {
			sb.append(child.parcoursPrefixe());
		}
		return sb.toString();    
	}		
	
	public String parcoursPostfixe() {
		StringBuilder sb = new StringBuilder();
		for (ArbreNAire<T> child : this.children) {
			sb.append(child.parcoursPostfixe());
		}
		sb.append(this.value).append(" ");
		return sb.toString();
	}
	
	public String parcoursLargeur() {
		StringBuilder sb = new StringBuilder();
		Queue<ArbreNAire<T>> file = new LinkedList<>();
		file.add(this);
		while (!file.isEmpty()) {
			ArbreNAire<T> courant = file.poll();
			sb.append(courant.value).append(" ");
			for (ArbreNAire<T> child : courant.children) {
				file.add(child);
			}
		}
		return sb.toString();
	}
	
	@Override
	public String toString() {        
		return parcoursPrefixe();    
	}
	
	public static void main (String[] args) {		
	ArbreNAire<String> cinq = new ArbreNAire<>("5");        
	ArbreNAire<String> six = new ArbreNAire<>("6");                
	ArbreNAire<String> deux = new ArbreNAire<>("2");        
		
	deux.ajoutChild(cinq);        
	deux.ajoutChild(six);
        
    ArbreNAire<String> trois = new ArbreNAire<>("3");        
    ArbreNAire<String> quatre = new ArbreNAire<>("4");
    ArbreNAire<String> un = new ArbreNAire<>("1");        
    
    un.ajoutChild(deux);        
    un.ajoutChild(trois);        
    un.ajoutChild(quatre);
        
    System.out.println("Parcours préfixé N-aire : " + un.parcoursPrefixe());	
		
	ArbreNAire<String> html = new ArbreNAire<>("html");
	ArbreNAire<String> head = new ArbreNAire<>("head");
	ArbreNAire<String> body = new ArbreNAire<>("body");
		
	html.ajoutChild(head);
	html.ajoutChild(body);
		
	ArbreNAire<String> title = new ArbreNAire<>("title(Page test)");
	head.ajoutChild(title);
		
	ArbreNAire<String> h1 = new ArbreNAire<>("h1(Titre niveau 1)");
	ArbreNAire<String> p = new ArbreNAire<>("p(Ceci est un paragraphe)");
		
	body.ajoutChild(h1);
	body.ajoutChild(p);
		
	System.out.println("Parcours du DOM HTML (préfixé) : "+ html.parcoursPrefixe());
	System.out.println("Parcours du DOM HTML (postfixé) : "+ html.parcoursPostfixe());
	System.out.println("Parcours du DOM HTML (largeur) : "+ html.parcoursLargeur());
	}
}
