package Collections;

import java.util.HashSet;
import java.util.Set;

public class Hashset22 {
	
	public void HashsetTest() {
		
		Set<Integer> set= new HashSet<Integer>();
		              set.add(101);
		              set.add(202);
		              set.add(303);
		              set.add(103);
		              set.add(303);
		              set.add(null);
		              for(Integer i: set) {
		            	  System.err.println(i);
		            	  
		              }
	}
	public static void main(String[] args) {
		Hashset22 hs=new Hashset22();
		hs.HashsetTest();
	}

}

// it allows null value 