package tp6;
import java.util.*;

public class GestionMatiere {
	public static void main(String[] args) {
		HashSet<String> M = new HashSet<>();
        M.add("Math");
        M.add("Physique");
        M.add("Arab");
        
//En HashSet pas de doublon
        
        for(String i: M) {
        	System.out.println(i);
        }
        
        TreeSet<String> M2 = new TreeSet<>(M);
        
        System.out.println(M2);
        
//TreeSet trie les matières
	}
}
