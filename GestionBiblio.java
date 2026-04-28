package tp6;
import java.util.*;

public class GestionBiblio {
	public int ISBN;
	public String Titre;
	public String Auteur;
	public int Ans;
	
	public GestionBiblio(int ISBN, String Titre, String Auteur, int Ans) {
		this.ISBN = ISBN;
		this.Titre = Titre;
		this.Auteur = Auteur;
		this.Ans = Ans;
	}
	public String toString() {
		return ISBN + " - " + Titre + " - " + Auteur + " - " + Ans;
	}
	

	public static void main(String[] args) {
		ArrayList<GestionBiblio> livre = new ArrayList<>();
		
		livre.add(new GestionBiblio(123, "Il était une fois", "Rose", 2005));
		livre.add(new GestionBiblio(124, "I'm Malala", "Malala", 2015));
		livre.add(new GestionBiblio(130, "Sinbad le marin", "Ali", 1865));
		livre.add(new GestionBiblio(126, "Les misérables", "Victor Hugo", 1862));
		GestionBiblio L1 = new GestionBiblio(126, "Les misérables", "Victor Hugo", 1862);
		HashSet<GestionBiblio> Categories = new HashSet<>();
		
		for(GestionBiblio i: livre) {
			if(i.Ans > 1900) {Categories.add(i);}
		}
		
		Etudiant e1 = new Etudiant(12, "Amina", 18.75);
		HashMap<Etudiant, ArrayList<GestionBiblio>> emprunts = new HashMap<>();
		
		emprunts.put(e1, new ArrayList<>());
		emprunts.get(e1).add(livre.get(0));	
		System.out.println(emprunts);
		
		int E = 0;
		for (GestionBiblio l : livre) {
	        if (l.ISBN == 124) {
	            E = 1;
	        }
	    }
	    if(E == 1) {System.out.println("Exist");} else {System.out.println("Not Exist");}
        
	    livre.remove(0);
	    
	    System.out.println(livre);
	}
}
