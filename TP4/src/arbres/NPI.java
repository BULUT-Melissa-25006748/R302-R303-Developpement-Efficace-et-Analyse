package arbres;

public class NPI {    
    public static int evaluer(String e) {        
        MaPile<Integer> pile = new MaPile<>();       
        int i = 0; 
        while (i < e.length()) {            
            char t = e.charAt(i);
            
            if (Character.isWhitespace(t)) {
                i++;
                continue;
            }
            if (Character.isDigit(t)) {                
                pile.empiler(Character.getNumericValue(t));            
            }             
            else if (t == '+' || t == '-' || t == '*') {                
                int y = pile.depiler();                 
                int x = pile.depiler();                       
                int r = 0;
                
                switch (t) {                    
                    case '+':                        
                        r = x + y;                        
                        break;                    
                    case '-':                        
                        r = x - y;                        
                        break;                    
                    case '*':                        
                        r = x * y;                        
                        break;                
                }
                pile.empiler(r);            
            }  
            i++; 
        }
        return pile.depiler();    
    }
 
    public static void main(String[] args) {        
        String expr1 = "2 3 + 5 * 9 1 3 4 + + 3 * - -";        
        System.out.println("Résultat de [" + expr1 + "] = " + evaluer(expr1));   
        String expr2 = "52+83-*";        
        System.out.println("Résultat de [" + expr2 + "] = " + evaluer(expr2));
        
        // Vérification directe depuis l'arbre de l'expression (5 + 2) * 8
        SinglyListArbreClass<String> arbre1 = new SinglyListArbreClass<>(
            "*",
            new SinglyListArbreClass<>("+", new SinglyListArbreClass<>("5"), new SinglyListArbreClass<>("2")),
            new SinglyListArbreClass<>("8")
        );
        String npiArbre1 = arbre1.parcoursPostfixe();
        System.out.println("Arbre ((5 + 2) * 8) -> NPI [" + npiArbre1.trim() + "] = " + evaluer(npiArbre1));
        
        // Vérification directe depuis l'arbre de l'exercice 2 : (2 + 3) * 5 - (9 - (1 + (3 + 4)) * 3)
        SinglyListArbreClass<String> gauche = new SinglyListArbreClass<>(
            "*",
            new SinglyListArbreClass<>("+", new SinglyListArbreClass<>("2"), new SinglyListArbreClass<>("3")),
            new SinglyListArbreClass<>("5")
        );
        SinglyListArbreClass<String> droite = new SinglyListArbreClass<>(
            "-",
            new SinglyListArbreClass<>("9"),
            new SinglyListArbreClass<>(
                "*",
                new SinglyListArbreClass<>(
                    "+",
                    new SinglyListArbreClass<>("1"),
                    new SinglyListArbreClass<>("+", new SinglyListArbreClass<>("3"), new SinglyListArbreClass<>("4"))
                ),
                new SinglyListArbreClass<>("3")
            )
        );
        SinglyListArbreClass<String> arbreExo2 = new SinglyListArbreClass<>("-", gauche, droite);
        String npiExo2 = arbreExo2.parcoursPostfixe();
        System.out.println("Arbre exo 2 -> NPI [" + npiExo2.trim() + "] = " + evaluer(npiExo2));
    }
}