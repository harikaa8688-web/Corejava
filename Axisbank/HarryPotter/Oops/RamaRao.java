package Oops;

public class RamaRao {
	
	public void Scooty() {
		System.out.println("Grand parent scooty method...");
	}
	public void theater() {
		System.out.println("Grand parent theater method...");
	}
	public void mall() {
		System.out.println("Grand parent mall method...");
	}
	
	public static void main(String[] args) {
		RamaRao r= new RamaRao();
		
		r.Scooty();
		r.theater();
	}

}
