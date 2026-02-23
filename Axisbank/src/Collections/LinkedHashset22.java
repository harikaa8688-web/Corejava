package Collections;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashset22 {
	
	public void LinkedhashsetTest() {
		
		Set<Integer> set= new LinkedHashSet<Integer>();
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
               LinkedHashset22 hs=new LinkedHashset22();
                hs.LinkedhashsetTest();
}

		 
	}


// it flows order 
// it allows null value.