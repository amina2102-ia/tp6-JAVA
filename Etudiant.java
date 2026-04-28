package tp6;
import java.util.*;

public class Etudiant {
	public int Id;
	public String Nom;
	public double Moyenne;
	
	public Etudiant(int Id, String Nom, double Moyenne) {
		this.Id = Id;
		this.Nom = Nom;
		this.Moyenne = Moyenne;
	}
	public String toString() { 
		return Id + " - " + Nom + " - " + Moyenne; 
		}
	
	public static void main(String[] args) {
		
		ArrayList<Etudiant> liste = new ArrayList<>();
		
		liste.add(new Etudiant (1111, "Ali", 16.00));
		liste.add(new Etudiant (2222, "Adil", 18.50));
		liste.add(new Etudiant (3333, "Samira", 19.50));
		liste.add(new Etudiant (4444, "Said", 11.00));
		liste.add(new Etudiant (5555, "Dihya", 10.00));
		Etudiant e = new Etudiant(1111, "Ali", 16.00);
		
		for(Etudiant i: liste) { System.out.println(i);}
		
		boolean t = false;

		for(Etudiant i : liste){
		    if(i.Nom.equals(e.Nom)){
		        t = true;
		        break;
		    }
		}
		System.out.println(t);
	    
		liste.remove(2);
		
		liste.sort((e1,e2) -> Double.compare(e1.Moyenne, e2.Moyenne));
		
		System.out.println(liste);
		
		Etudiant max = liste.get(0);
		
		for(Etudiant i: liste){
			if(i.Moyenne > max.Moyenne) {max = i;}
			}
		System.out.println(max);
	}
}

