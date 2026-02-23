package Collections;

import java.util.Hashtable;
import java.util.Map.Entry;


public class HashTable22 {
	
	public void hashtableTest() {
		
		Hashtable<String, Integer> ht= new Hashtable<String, Integer>();
		                        ht.put("AB123", 101);
		                        ht.put("BA123", 102);
		                        ht.put("YZ123", 103);
		                        ht.put("ZY123", 104);
		                        ht.put("MN123", 105);
		                        ht.put("NM123", 106);
		                        
		                for (Entry<String, Integer> entry:ht.entrySet()) {
		                	System.out.println(entry.getKey()+"     "+entry.getValue());
		                	
		     }                             
	}
	
	public static void main(String[] args) {
		HashTable22 h= new HashTable22();
		h.hashtableTest();
	}
}
