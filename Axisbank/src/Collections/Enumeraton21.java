package Collections;

import java.util.Enumeration;
import java.util.Vector;

public class Enumeraton21 {
	
	public void enumerationTest() {
		Vector<String> v= new Vector<String>();
		               v.add("Deepika Padukone");
		               v.add("Harry Potter");
		               v.add("Damon");
		               v.add("NM");
		     Enumeration<String> en=v.elements();
		     
		     while(en.hasMoreElements()) {
		    	 System.out.println(en.nextElement());
		     }
		
	}

	public static void main(String[] args) {
		Enumeraton21 e= new Enumeraton21();
		e.enumerationTest();
	}
}

// legacy  class to iterate