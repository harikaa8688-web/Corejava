package Collections;

import java.util.Vector;

public class Vector21 {
	
	public void vectorTest() {
		
		Vector<String> v= new Vector<String>();
		             v.add("Harika");
		             v.add("Anusha");
		             v.add("Sowmya");
		             v.add("Shabeena");
		             v.add(1, "Deepu");        
		             for(String str:v) {
		            	 
		            	 System.out.println(str);
		            	 
		             }
	}
	public static void main(String[] args) {
		Vector21 v1= new Vector21();
		  v1.vectorTest();
	}

}
