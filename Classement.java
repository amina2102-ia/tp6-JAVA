package tp6;
import java.util.*;
public class Classement {

	public static void main(String[] args) {
		TreeMap<Integer, String> C = new TreeMap<>();
		
		C.put(21, "Dima");
		C.put(13, "Sif");
		C.put(1, "Houda");
		C.put(112, "Sofi");
		C.put(3, "Adam");
		C.put(140, "Hala");
        
		System.out.println(C);
		System.out.println(C.get(C.firstKey()));
		System.out.println(C.get(C.lastKey()));
		
		for(Integer i: C.keySet()) {
			if (i>100) {System.out.println(i);}
		}
	}

}
