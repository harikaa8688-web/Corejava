package Collections;

import java.util.ArrayList;
import java.util.LinkedList;

public class ListTest21 {

	public void arrayListtest() {
		
		// <> - generic 
		// <E>- element type - use only classes
		//type - Integer, String, double, Employee, customer
		
		ArrayList<Integer> al=new ArrayList<Integer>(); // object for Array list
		                 al.add(10); // to add the data (add method)
		                 al.add(20); 
		                 al.add(30);
		                 al.add(40);
		                 al.add(50);
		                 al.add(1, 25); // if we replace the new value particular index remaining index will moving forward 
		                 al.remove(0); // if we remove particular index value remaining index it will move backward
		                    System.out.println(al.get(4)); // to get directly element on the specific index
		                    System.out.println("=======================================");
		        
		     for(int i=0;i<al.size();i++) {
		    	 System.out.println(al.get(i)); // to read the data (get method)
		   
		     }  
		     System.out.println("============================================");
		     for(Integer val:al) {
		    	 System.out.println(val);
		    	 
		     }
		                    
	}
	
	public void LinkedListTest() {
		
		LinkedList<Integer> li=new LinkedList<Integer>();
		
		                   li.add(10);
		                   li.add(20);
		                   li.add(30);
		                   li.add(40);
		                   li.add(1, 45);
		          for(Integer i:li) {
		        	  System.out.println(i);
		          }         
		                                   
	}
	public static void main(String[] args) {
		ListTest21 lt= new ListTest21();
		//lt.arrayListtest();
		lt.LinkedListTest();
	}
}


// default capacity is 10

// index base it will store data 
