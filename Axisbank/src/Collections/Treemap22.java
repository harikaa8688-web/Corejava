package Collections;

import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;

public class Treemap22 {
	
	public void treemapTest() {
		
		Map<String, String> map= new TreeMap<String, String>();
                 //key         // value
        map.put("CFNPT8357P", "Harika");   // entry
        map.put("BHGDJ8765U", "Anusha");
        map.put("HJKL8765P", "Anusri");
        map.put("ASDFG6789I", "Susmitha");
        map.put("BHGDJ8765U", "Shabeena");
        map.put("HkKL8765P", "Anusha");
	    map.put("ABC3564H", null);
	    //map.put(null, "Susmitha");
	    
          for(Entry<String, String> entry:map.entrySet()) {
         System.out.println(entry);

  }   
	}
	public static void main(String[] args) {
		Treemap22 t= new Treemap22();
		t.treemapTest();
	}
}

// tree map can not have null key can have null value

