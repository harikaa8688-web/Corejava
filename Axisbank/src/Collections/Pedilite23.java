package Collections;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Pedilite23 {
	Integer pid;
	String pname;
	Double price;
	public Pedilite23(Integer pid, String pname, Double price) {
		super();
		this.pid = pid;
		this.pname = pname;
		this.price = price;
	}
	
	
	@Override
	public String toString() {
		return "Pedilite23 [pid=" + pid + ", pname=" + pname + ", price=" + price + "]";
	}


	public static void main(String[] args) {
		Pedilite23 p1 = new Pedilite23(102, "Fevicol", 10.5);
	    Pedilite23 p2 = new Pedilite23(103, "m-seal", 5.5);
	    Pedilite23 p3 = new Pedilite23(101, "Fevikwik", 12.5);
	    Pedilite23 p4 = new Pedilite23(100, "anabond", 140.5);
	    
	    List<Pedilite23> list = Arrays.asList(p1,p2,p3,p4);
	    
	    
	   // BasedOnId23 bi=new BasedOnId23();
	   // Collections.sort(list, bi);
	
	    //Collections.sort(list, new BasedonName23());
	    
	   // Collections.sort(list, new BasedonPrice23());
	
	    String property="price";
	    String orderType="Asc"; // depend on front end field data 
	    
	    if(property.equals("pname")) {
	    	Collections.sort(list, new BasedonName23());
	    }else if(property.equals("Price")) {
	    	Collections.sort(list, new BasedonPrice23());
	    }else if(property.equals("pid")) {
	    	Collections.sort(list,new BasedOnId23());
	    }
	    
	    if(orderType.equals("DSC")) {
	    	Collections.reverse(list);
	    	
	    }
	    
	    for(Pedilite23 pedilite:list) {
	    	System.out.println(pedilite);
	    	
	    }
	}
}


// natural sorting order comparable
// customized sorting order comparator