package Collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class MapTest22 {
	
	public void HashmapTest() {
		
		Map<String, String> map=new HashMap<String, String>();
		      
		                    map.put("CFNPT8357P", "Harika");   // entry
		                    map.put("BHGDJ8765U", "Anusha");
		                    map.put("HJKL8765P", "Anusri");
		                    map.put("ASDFG6789I", "Susmitha");
		                   // map.put("BHGDJ8765U", "Shabeena"); // it does not allow duplicate keys
		                    // it allows duplicate values 
		                    map.put("HkKL8765P", "Anusha");
		                    
		  for(Entry<String, String> entry:map.entrySet()) {
			  System.out.println(entry);
			  
		  }                  
	}

	public static void main(String[] args) {
		MapTest22 mt=new MapTest22();
		mt.HashmapTest();
	}
}
