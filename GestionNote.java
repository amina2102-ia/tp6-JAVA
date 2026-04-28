package tp6;
import java.util.*;
public class GestionNote {
	public static void main(String[] args) {
		HashMap<String, Double> T = new HashMap<>();
		T.put("Salim", 17.5);
		T.put("Karim", 12.25);
		T.put("Omar", 18.5);
		T.put("Tasnim", 10.01);
		
		for(Double note: T.values()) {
			System.out.println(note);
		}
		System.out.println(T.get("Omar"));
		T.put("Karim", 14.5);
		T.remove("Tasnim");
		double s, M;
		s = 0.0;
		for(Double note: T.values()) {
			s += note;
		}
		M = s/4;
		System.out.println(M);
	}
}
