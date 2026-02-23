package Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class Itrtest21 {
	
	public void iteratorTest() {
		
		List<Integer> a1=new ArrayList<Integer>();
		              a1.add(10);
		              a1.add(20);
		              a1.add(30);
		              a1.add(40);
		Iterator<Integer> itr=a1.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
			
		}	
	}
public void ListiteratorTest() {
		
		List<Integer> a1=new ArrayList<Integer>();
		              a1.add(10);
		              a1.add(20);
		              a1.add(30);
		              a1.add(40);
		              
		     // it traverse data from forward to backward direction.         
		ListIterator<Integer> itr=a1.listIterator();
		
		while(itr.hasNext()) {      //  forward
			System.out.println(itr.next());
		}	
		System.out.println("======================================");
		
		while(itr.hasPrevious()) {
			System.out.println(itr.previous()); // we use for backward but with out forward it will not work 
			
		}
	}
	
	public static void main(String[] args) {
		Itrtest21 i= new Itrtest21();
		//i.iteratorTest();
		i.ListiteratorTest();
	}

}

// non legacy  class to iterate 


