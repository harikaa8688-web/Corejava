package Collections;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.CopyOnWriteArrayList;

public class Concurrent22 {
	
	public void OnList() {
		
		List<Integer> l = new CopyOnWriteArrayList<Integer>();
		
		              l.add(101);
		              l.add(201);
		              l.add(301);
		              l.add(401);
		              l.add(501);
		              l.add(601);
		     
		     for (Integer i:l) {
		    	 if(i==301) {
		    		 l.add(801);
		    	 }
		    	
		    	 System.out.println(i); 
		     } 
		     System.out.println("=====================================================");
		     for(Integer i:l) {
		    	 
		    	 System.out.println(i);
		     }
		     
		    	 
		     }             
		             
	public static void main(String[] args) {
		Concurrent22 f= new Concurrent22();
		
		f.OnList();
	}

}

// duplicates allows 