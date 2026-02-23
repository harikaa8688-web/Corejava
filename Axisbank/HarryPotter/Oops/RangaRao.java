package Oops;

public class RangaRao extends RamaRao {
	
	public void Bike() {
		System.out.println("Parent bike method..");
	}
	
	public void House() {
		System.out.println("Parent house method...");
	}
	
	public void Property() {
		System.out.println("Parent propert method..");
	}
	public void shop() {
		System.out.println("parent shop method...");
	}

	public static void main(String[] args) {
		RangaRao r= new RangaRao();
		
		r.Bike();
		r.House();
	}
}
