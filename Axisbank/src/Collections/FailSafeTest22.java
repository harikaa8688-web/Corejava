package Collections;

import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

public class FailSafeTest22 {
	
	public void onMap() {
		
		Map<Integer, String> map = new ConcurrentHashMap<Integer, String>();
		                     map.put(101, "ABC");
		                     map.put(102, "KFC");
		                     map.put(103, "Domino's");
		                     map.put(104, "Burger King");
		                     map.put(105, "Starbucks");
		                     map.put(106, "MC Donalds");
		      for(Entry<Integer, String> entry: map.entrySet()) {
		    	  if(entry.getKey()==102) {
		    		  
		    		  map.put(111, "Leon's");
		    		  map.remove(106);
		    	  }
		    	 
		      }  
		      System.err.println("===========================================================================");
		      
		      for(Entry<Integer, String> entry: map.entrySet()) {
		    	  System.out.println(entry); 
		      }
	}
	public static void main(String[] args) {
		FailSafeTest22 fs= new FailSafeTest22();
		fs.onMap();
	}

}

// it doesn't allows duplicates
