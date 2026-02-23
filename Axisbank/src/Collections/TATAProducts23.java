package Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import Loops.ArryTest;

public class TATAProducts23 implements Comparable<TATAProducts23>{
	
	int id;
	String name;
	double price;
	public TATAProducts23(int id, String name, double price) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
	}
	
	@Override
	public int compareTo(TATAProducts23 o) {

		//return this.id-o.id;  // based on id
		//return (int) (this.price-o.price);  // based on price
		return this.name.compareTo(o.name); // based on name
	}

	@Override
	public String toString() {
		return "TATAProducts23 [id=" + id + ", name=" + name + ", price=" + price + "]";
	}

	public static void main(String[] args) {
		TATAProducts23 t1= new TATAProducts23(101, "TCS", 25.08);
		TATAProducts23 t2= new TATAProducts23(108, "Titan", 5.35);
		TATAProducts23 t3= new TATAProducts23(117, "Startbucks", 2.40);
		TATAProducts23 t4= new TATAProducts23(104, "TATA Salt", 9.73);
		TATAProducts23 t5= new TATAProducts23(102, "TATA Water", 76.19);
		TATAProducts23 t6= new TATAProducts23(100, "Tanishqu", 47.80);
		
		List<TATAProducts23> list= new  ArrayList<TATAProducts23>();
		                     list.add(t1);
		                     list.add(t2);
		                     list.add(t3);
		                     list.add(t4);
		                     list.add(t5);
		                     list.add(t6);
		                     
		                     Collections.sort(list);
		                     
		                     for(TATAProducts23 i:list) {
		                    	 System.out.println(i);
		                    	 
		                     }
		               	
		
	}
	
}
