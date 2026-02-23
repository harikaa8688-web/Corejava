package Collections;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

public class Concurrentset22 {
	
	public void OnSet() {
		
		Set<Integer> set= new CopyOnWriteArraySet<Integer>();
		             set.add(90);
		             set.add(80);
		             set.add(70);
		             set.add(60);
		             set.add(50);
		     for (Integer i:set) {
		    	 set.add(12);
		    	 set.remove(70);
		    	 System.out.println(i);
		     }  
		     System.out.println("=============================================");
		     for(Integer i:set) {
		    	 System.out.println(i);
		    	 
		     }
	}
	public static void main(String[] args) {
		Concurrentset22 c= new Concurrentset22();
		c.OnSet();
	}

}

// doesn't  allow duplicate values