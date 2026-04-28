package tp6;

import java.util.*;

public class Client {
	public int Numero;
	public String Nom; 

	public Client(int Numero, String Nom) {
		this.Numero = Numero;
		this.Nom = Nom;
	}
	public String toString() {
		return Numero + " - " + Nom;
	}
	public static void main(String[] args) {
		LinkedList<Client> liste = new LinkedList<>();
		liste.add(new Client (45, "Samir"));
		liste.add(new Client (12, "Rim"));
		liste.add(new Client (1, "Nawal"));
		liste.add(new Client (10, "Taha"));
		
		System.out.println(liste);
		
		liste.removeFirst();
		
		liste.addLast(new Client (20, "Nariman"));
		
		System.out.println(liste.getFirst());
	}
}
