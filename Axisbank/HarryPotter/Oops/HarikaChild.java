package Oops;

public class HarikaChild extends RangaRao {
	
	public void Bike() {
		System.out.println("Child bike method..");
	}
	public void watch() {
		System.out.println("Child watch method...");
	}
	public void car() {
		System.out.println("child car method...");
	}
	public static void main(String[] args) {
		HarikaChild h = new HarikaChild();
		
		h.watch();
		h.car();
		h.Bike();
		h.House();
		
		RangaRao r= new RangaRao();
		   r.Bike();
		   
	   RangaRao r1 = new HarikaChild();   // Super class reference and subclass object 
		   
		   r1.House(); // parent data only we can access child specific methods we can not access
		   
	}

}
