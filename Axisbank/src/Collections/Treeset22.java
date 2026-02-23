package Collections;

import java.util.Set;
import java.util.TreeSet;

public class Treeset22 {
	
	public void TreesetTest() {
		
		Set<Integer> str=new TreeSet<Integer>();
		             str.add(101);
		             str.add(102);
		             str.add(103);
		             str.add(104);
		             str.add(102);
		             //str.add(null);
		        for(Integer i:str) {
		        	System.out.println(i);
		        	
		        }                 
	}

	public static void main(String[] args) {
		Treeset22 ts= new Treeset22();
		ts.TreesetTest();
	}
}

// it doesn't allow null value'